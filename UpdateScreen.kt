// UDU "Check for updates" screen (native Kotlin + Compose) — pre-wired, Path A.
// DeltaDeck fills __GITHUB_REPO__ at repo creation. Engine: delta-android (Udu object).
package __PACKAGE_ID__

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.delta.udu.*
import kotlinx.coroutines.launch

@Composable
fun UpdateScreen() {
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("Tap Check to look for a small update.") }
    var progress by remember { mutableFloatStateOf(0f) }
    val ctx = androidx.compose.ui.platform.LocalContext.current

    Column(Modifier.padding(20.dp)) {
        Text(status)
        Spacer(Modifier.height(16.dp))
        LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            scope.launch {
                status = "Checking… (uses ~1 KB)"
                when (val r = Udu.check(repo = "__GITHUB_REPO__")) {
                    is CheckResult.UpToDate -> status = "You are on the latest version ✅"
                    is CheckResult.UpdateAvailable -> {
                        status = "v${r.manifest.versionName}: ${r.patchBytes / 1e6} MB patch " +
                            "instead of ${r.fullBytes / 1e6} MB. Downloading…"
                        when (val done = Udu.downloadAndApply(r.manifest) { a, b -> progress = a / b.toFloat() }) {
                            is ApplyResult.ReadyToInstall -> {
                                status = "Ready — Android will ask you to confirm Install."
                                Udu.install(ctx, done.apk)
                            }
                            is ApplyResult.Error -> status = "Problem: ${done.reason}. Will retry with full APK."
                        }
                    }
                    is CheckResult.Error -> status = "Could not check now — try again later."
                }
            }
        }) { Text("Check for updates") }
    }
}
