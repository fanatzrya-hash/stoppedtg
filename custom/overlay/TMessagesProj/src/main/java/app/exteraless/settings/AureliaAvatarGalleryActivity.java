package app.exteraless.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.R;
import org.telegram.messenger.utils.PhotoUtilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.AureliaStyle;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public final class AureliaAvatarGalleryActivity extends BaseFragment {
    private static final int AVATAR_COUNT = 41;
    private static final int COLUMNS = 5;
    private static final int ROWS = 9;

    private Bitmap atlas;
    private final Bitmap[] avatars = new Bitmap[AVATAR_COUNT];
    private RecyclerListView listView;
    private GridLayoutManager layoutManager;
    private int bottomInset;

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public View createView(Context context) {
        atlas = BitmapFactory.decodeResource(context.getResources(), R.drawable.aurelia_avatar_atlas);
        if (atlas == null || atlas.getWidth() % COLUMNS != 0 || atlas.getHeight() % ROWS != 0) {
            throw new IllegalStateException("Aurelia avatar atlas is missing or has invalid dimensions");
        }

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("Образы Aurelia");
        actionBar.setCastShadows(false);
        actionBar.setAddToContainer(false);
        actionBar.setBackgroundColor(AureliaStyle.BACKGROUND);
        actionBar.setItemsColor(AureliaStyle.ACCENT, false);
        actionBar.setItemsBackgroundColor(0x20FFFFFF, false);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) finishFragment();
            }
        });

        FrameLayout content = new FrameLayout(context);
        content.setBackgroundColor(AureliaStyle.BACKGROUND);

        listView = new RecyclerListView(context, getResourceProvider());
        layoutManager = new GridLayoutManager(context, 4);
        listView.setLayoutManager(layoutManager);
        listView.setAdapter(new AvatarAdapter());
        listView.setClipToPadding(false);
        listView.setVerticalScrollBarEnabled(false);
        listView.setSelectorDrawableColor(Color.TRANSPARENT);
        listView.setOnItemClickListener((view, position) -> confirmApply(position));
        content.addView(listView, LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.FILL));

        content.addView(actionBar, LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP));
        content.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            int width = right - left;
            int columns = Math.max(3, Math.min(8, width / AndroidUtilities.dp(88)));
            if (layoutManager.getSpanCount() != columns) {
                layoutManager.setSpanCount(columns);
            }
            updateListPadding();
        });

        fragmentView = content;
        updateListPadding();
        return content;
    }

    @Override
    public void onInsets(int left, int top, int right, int bottom) {
        bottomInset = bottom;
        updateListPadding();
    }

    @Override
    public boolean isLightStatusBar() {
        return false;
    }

    private void updateListPadding() {
        if (listView == null) return;
        int top = AndroidUtilities.statusBarHeight + ActionBar.getCurrentActionBarHeight()
                + AndroidUtilities.dp(12);
        int bottom = bottomInset + AndroidUtilities.dp(20);
        listView.setPadding(AndroidUtilities.dp(8), top, AndroidUtilities.dp(8), bottom);
    }

    private Bitmap avatar(int index) {
        if (index < 0 || index >= AVATAR_COUNT || atlas == null) return null;
        if (avatars[index] == null) {
            int cellWidth = atlas.getWidth() / COLUMNS;
            int cellHeight = atlas.getHeight() / ROWS;
            avatars[index] = Bitmap.createBitmap(atlas,
                    (index % COLUMNS) * cellWidth,
                    (index / COLUMNS) * cellHeight,
                    cellWidth, cellHeight);
        }
        return avatars[index];
    }

    private void confirmApply(int index) {
        if (index < 0 || index >= AVATAR_COUNT) return;
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Установить образ?")
                .setMessage("Выбранное изображение станет фотографией профиля Telegram.")
                .setNegativeButton("Отмена", null)
                .setPositiveButton("Установить", (dialog, which) -> applyAvatar(index))
                .show();
    }

    private void applyAvatar(int index) {
        Bitmap bitmap = avatar(index);
        if (bitmap == null) return;
        File directory = new File(ApplicationLoader.applicationContext.getCacheDir(), "aurelia_avatars");
        if (!directory.exists() && !directory.mkdirs()) {
            showError("Не удалось подготовить файл аватара.");
            return;
        }
        File file = new File(directory, "aurelia_avatar_" + (index + 1) + ".jpg");
        try (FileOutputStream output = new FileOutputStream(file)) {
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 96, output)) {
                showError("Не удалось сохранить изображение аватара.");
                return;
            }
            output.flush();
        } catch (IOException error) {
            showError("Не удалось сохранить изображение аватара.");
            return;
        }
        MediaController.PhotoEntry entry = new MediaController.PhotoEntry(
                0, 0, 0, file.getAbsolutePath(), 0, false, 0, 0, 0);
        PhotoUtilities.setImageAsAvatar(entry, this, null);
    }

    private void showError(String message) {
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Aurelia")
                .setMessage(message)
                .setPositiveButton("Закрыть", null)
                .show();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        for (int i = 0; i < avatars.length; i++) {
            if (avatars[i] != null && !avatars[i].isRecycled()) avatars[i].recycle();
            avatars[i] = null;
        }
        if (atlas != null && !atlas.isRecycled()) atlas.recycle();
        atlas = null;
    }

    private final class AvatarAdapter extends RecyclerListView.SelectionAdapter {
        @Override
        public boolean isEnabled(RecyclerView.ViewHolder holder) {
            return true;
        }

        @Override
        public int getItemCount() {
            return AVATAR_COUNT;
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            AvatarCell cell = new AvatarCell(parent.getContext());
            cell.setLayoutParams(new RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, AndroidUtilities.dp(84)));
            return new RecyclerListView.Holder(cell);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            ((AvatarCell) holder.itemView).setAvatar(avatar(position));
        }
    }

    private static final class AvatarCell extends FrameLayout {
        private final ImageView image;

        AvatarCell(Context context) {
            super(context);
            setFocusable(true);
            setClickable(true);
            image = new ImageView(context);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            image.setClipToOutline(true);

            GradientDrawable border = new GradientDrawable();
            border.setShape(GradientDrawable.OVAL);
            border.setColor(AureliaStyle.SURFACE_RAISED);
            border.setStroke(Math.max(1, AndroidUtilities.dp(1)), 0x55F2E6D8);
            setBackground(border);

            GradientDrawable mask = new GradientDrawable();
            mask.setShape(GradientDrawable.OVAL);
            mask.setColor(Color.WHITE);
            image.setBackground(mask);
            addView(image, LayoutHelper.createFrame(64, 64, Gravity.CENTER));
        }

        void setAvatar(Bitmap bitmap) {
            image.setImageBitmap(bitmap);
        }
    }
}
