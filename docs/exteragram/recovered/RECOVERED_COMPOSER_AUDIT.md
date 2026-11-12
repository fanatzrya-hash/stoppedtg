> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Abysside composer architecture audit

Date: 2026-11-11  
Pinned upstream: `[historical source fork]/[historical source fork]@c83765c4151d50ba514325ddf0a3262769729dc6`  
Source: `TMessagesProj/src/main/java/org/telegram/ui/Components/ChatActivityEnterView.java`

## Verified native view hierarchy

The composer is not a flat row of independent buttons. The pinned upstream builds several overlapping containers with stateful transitions:

- `textFieldContainer` is the root bottom field container.
- `messageEditTextContainer` holds the text input, emoji control, attachment control and rich-draft preview.
- `sendButtonContainer` is a 100dp-wide right-side container; clipping is disabled so native send/recording animations can extend outside its bounds.
- `audioVideoButtonContainer` is a child of `sendButtonContainer`. It owns the native touch/gesture state machine for voice and round-video recording.
- `audioVideoSendButton` is the visible state icon (static or animated implementation, depending on user setting).
- `sendButton` is a separate native `SendButton` with `sendMessage()` click and `onSendLongClick` behavior.
- `cancelBotButton` is another stateful control in the send container.
- `attachButton` delegates to `delegate.didPressAttachButton()`.
- `emojiButton` is a native input-mode control.
- `aiButton` is a separate AI Editor action.
- `richDraftPreview` and scheduled-message state change the input margins and visible controls.

## Verified voice/video state machine

In the native `audioVideoButtonContainer.onTouchEvent` path:

1. A delayed hold (150ms when both voice and round-video are available) starts the current recording mode.
2. A short tap can switch recording mode through `delegate.onSwitchRecordMode(!isInVideoMode())`, followed by `setRecordVideoButtonVisible(...)`.
3. Horizontal gesture movement controls cancel/send behavior.
4. Vertical movement can lock recording through `recordCircle.setLockTranslation` and `startLockTransition()`.
5. Release, cancel, permission-denied, paid-message and scheduled-message paths have separate branches.
6. Video recording uses `delegate.needStartRecordVideo(...)`; voice recording uses `MediaController` and `delegate.needStartRecordAudio(...)`.

Therefore the current microphone/video affordance is one stateful combined control, not two unrelated buttons. Splitting it into two independent buttons by simply adding icons would bypass the native mode state and risks breaking record, cancel, lock, pause, scheduled send and permission behavior.

## Current [legacy label] patch mapping

The guarded patch script currently:
- places attachment on the left edge of the input capsule;
- moves emoji to the right inside the input capsule;
- styles and sizes attachment, emoji, AI Editor and the audio/video container;
- changes the send icon and recording microphone resources;
- reserves input width for the right-side control group;
- preserves native send, recording, cancellation and AI Editor callbacks.

The existing implementation is intentionally a partial visual/layout integration. It does not yet implement a distinct permanent microphone button and a distinct permanent video button.

## Safe implementation sequence

1. Keep native `audioVideoButtonContainer` and its complete gesture handlers intact.
2. Map every mode transition and its current icon/visibility source before adding a second permanent control.
3. If separate mic/video controls are added, route both through the existing delegate/state APIs; do not directly call MediaController or CameraController from a new click listener.
4. Keep send, schedule, bot-cancel, AI Editor, attachment, emoji, rich-draft, reply/edit and recording overlays as separate native states.
5. Add layout only after measuring the actual available width and checking 360dp-class compact devices, large font scale and keyboard-open state.
6. Use accessibility labels and touch targets at least 44dp; ensure the combined record gesture remains accessible.
7. Run the pinned-source validation and full Gradle compile before marking the composer block implemented.

## Acceptance checklist

- [ ] Attachment opens the native attachment sheet in all chat types.
- [ ] Emoji opens/closes the native emoji panel without stealing text focus.
- [ ] AI Editor opens and returns rich draft correctly.
- [ ] Text send, send-long-press, schedule and silent-send behavior remain native.
- [ ] Voice record, pause, send, cancel gesture, lock gesture and cancel-by-system-event work.
- [ ] Round-video mode toggle, record, send, cancel and camera permission flow work.
- [ ] Restricted chats and user-level voice restrictions show the native hint.
- [ ] Bot inline cancellation remains functional.
- [ ] Reply/edit/forward/rich-draft previews do not overlap controls.
- [ ] No overlap at 360dp width, large font scale, landscape and keyboard open.
- [ ] Reduced-motion setting does not break native transition state.
- [ ] Accessibility traversal order and content descriptions are correct.

## Current status

Audit complete; no composer behavior was changed in this audit. A dedicated implementation pass is still required. Do not claim independent microphone and video controls are complete until the acceptance checklist is verified.
