package tj.rustamsafarovrs.stories

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

/**
 * Created by Rustam Safarov on 6/19/25.
 * github.com/rustamsafarovrs
 */

@Composable
internal fun ClickArea(
    config: StoriesDefaults,
    isPlaying: Boolean,
    previousClicked: () -> Unit,
    nextClicked: () -> Unit,
    playClicked: () -> Unit,
    pauseClicked: () -> Unit,
) {
    val clickToPauseEnabled = config.clickToPauseEnabled
    val latestConfig by rememberUpdatedState(config)
    val latestIsPlaying by rememberUpdatedState(isPlaying)
    val latestPreviousClicked by rememberUpdatedState(previousClicked)
    val latestNextClicked by rememberUpdatedState(nextClicked)
    val latestPlayClicked by rememberUpdatedState(playClicked)
    val latestPauseClicked by rememberUpdatedState(pauseClicked)

    Box(
        Modifier
            .fillMaxSize()
            .pointerInput(clickToPauseEnabled) {
                var resumeAfterLongPress = false

                detectTapGestures(
                    onPress = {
                        val wasPlaying = latestIsPlaying
                        try {
                            tryAwaitRelease()
                        } finally {
                            if (resumeAfterLongPress) {
                                resumeAfterLongPress = false
                                if (wasPlaying) latestPlayClicked()
                            }
                        }
                    },
                    // A disabled pause gesture must not consume long taps: they should
                    // still be handled as normal navigation taps on release.
                    onLongPress = if (clickToPauseEnabled) {
                        { _ ->
                            if (latestIsPlaying) {
                                resumeAfterLongPress = true
                                latestPauseClicked()
                            }
                        }
                    } else {
                        null
                    },
                    onTap = { offset ->
                        if (!latestConfig.clickToChangeEnabled) {
                            return@detectTapGestures
                        }

                        if (offset.x < size.width / 2) {
                            latestPreviousClicked()
                        } else {
                            latestNextClicked()
                        }
                    },
                )
            },
    )
}
