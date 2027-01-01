package com.purrfect.theme.launcher

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.GridLayoutManager
import com.purrfect.theme.R
import com.purrfect.theme.data.CatLauncherApp
import com.purrfect.theme.databinding.ActivityCatLauncherBinding
import java.util.concurrent.Executors

class CatLauncherActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCatLauncherBinding
    private lateinit var adapter: CatLauncherAdapter
    private val executor = Executors.newSingleThreadExecutor()
    private var apps: List<CatLauncherApp> = emptyList()

    private val catIcons = listOf(
        R.drawable.icon_phone,
        R.drawable.icon_messages,
        R.drawable.icon_camera,
        R.drawable.icon_gallery,
        R.drawable.icon_settings,
        R.drawable.icon_chrome,
        R.drawable.icon_youtube,
        R.drawable.icon_instagram,
        R.drawable.icon_whatsapp,
        R.drawable.icon_spotify,
        R.drawable.icon_play_store,
        R.drawable.ic_cat_mascot_welcome
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatLauncherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = CatLauncherAdapter { app -> openApp(app) }
        binding.rvApps.layoutManager = GridLayoutManager(this, 3)
        binding.rvApps.adapter = adapter
        binding.etSearch.doAfterTextChanged { query ->
            val text = query?.toString().orEmpty().trim()
            adapter.submitList(
                if (text.isEmpty()) apps else apps.filter { app ->
                    app.label.contains(text, ignoreCase = true) ||
                        app.packageName.contains(text, ignoreCase = true)
                }
            )
        }
        loadApps()
    }

    private fun loadApps() {
        executor.execute {
            val launcherIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            val loadedApps = packageManager.queryIntentActivities(launcherIntent, 0).mapNotNull { info ->
                val activityInfo = info.activityInfo ?: return@mapNotNull null
                if (activityInfo.packageName == packageName) return@mapNotNull null
                val label = info.loadLabel(packageManager)?.toString()
                    ?.takeIf { it.isNotBlank() }
                    ?: activityInfo.packageName
                CatLauncherApp(
                    label = label,
                    packageName = activityInfo.packageName,
                    activityName = activityInfo.name,
                    iconRes = catIcons[
                        (activityInfo.packageName.hashCode() and Int.MAX_VALUE) % catIcons.size
                    ]
                )
            }.distinctBy { it.packageName }.sortedBy { it.label.lowercase() }
            runOnUiThread {
                if (isDestroyed) return@runOnUiThread
                apps = loadedApps
                adapter.submitList(apps)
                binding.tvAppCount.text = getString(R.string.cat_launcher_app_count, apps.size)
                binding.tvEmpty.visibility = if (apps.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun openApp(app: CatLauncherApp) {
        val intent = packageManager.getLaunchIntentForPackage(app.packageName)
            ?: Intent().setComponent(ComponentName(app.packageName, app.activityName))
        try {
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(this, R.string.cat_launcher_open_error, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroy() {
        executor.shutdown()
        super.onDestroy()
    }
}
