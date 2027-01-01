package com.purrfect.theme.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.purrfect.theme.R
import com.purrfect.theme.data.CatIconItem
import com.purrfect.theme.data.CatWallpaper
import com.purrfect.theme.data.PurrfectCatalog
import com.purrfect.theme.data.SetupActionType
import com.purrfect.theme.data.SetupStep
import com.purrfect.theme.databinding.ActivityMainBinding
import com.purrfect.theme.databinding.DialogApplyThemeBinding
import com.purrfect.theme.databinding.DialogIconPreviewBinding
import com.purrfect.theme.utils.LauncherGuideHelper
import com.purrfect.theme.utils.ThemePreferencesManager
import com.purrfect.theme.utils.WallpaperHelper

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: ThemePreferencesManager
    private var selectedHomeWp: CatWallpaper = PurrfectCatalog.wallpapers.first()
    private var selectedLockWp: CatWallpaper = PurrfectCatalog.wallpapers[1]

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = ThemePreferencesManager(this)
        restoreSelectedPreviewState()
        setupLists()
        setupActions()
    }

    private fun restoreSelectedPreviewState() {
        val allWallpapers = PurrfectCatalog.photoWallpapers + PurrfectCatalog.wallpapers
        selectedHomeWp = allWallpapers.find { it.id == prefs.activeHomeWallpaperId }
            ?: PurrfectCatalog.wallpapers.first()
        selectedLockWp = allWallpapers.find { it.id == prefs.activeLockWallpaperId }
            ?: PurrfectCatalog.wallpapers[1]
        binding.ivPreviewHome.setImageResource(selectedHomeWp.drawableRes)
        binding.ivPreviewLock.setImageResource(selectedLockWp.drawableRes)
        binding.tvThemeStatus.text = if (prefs.isThemeApplied) {
            "Active: ${selectedHomeWp.name} + ${selectedLockWp.name}"
        } else {
            "Ready to style your Android"
        }
    }

    private fun setupLists() {
        binding.rvWallpapers.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvWallpapers.adapter = WallpaperAdapter(PurrfectCatalog.wallpapers) { wp ->
            showWallpaperTargetDialog(wp)
        }

        binding.rvPhotoWallpapers.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvPhotoWallpapers.adapter = WallpaperAdapter(PurrfectCatalog.photoWallpapers) { wp ->
            showWallpaperTargetDialog(wp)
        }

        binding.rvIcons.layoutManager = GridLayoutManager(this, 4)
        binding.rvIcons.adapter = IconPackAdapter(PurrfectCatalog.icons) { icon ->
            showIconPreviewDialog(icon)
        }

        binding.rvSetupSteps.layoutManager = LinearLayoutManager(this)
        binding.rvSetupSteps.adapter = SetupStepAdapter(PurrfectCatalog.setupSteps) { step ->
            handleSetupAction(step)
        }
    }

    private fun setupActions() {
        binding.btnApplyTheme.setOnClickListener {
            showApplyThemeDialog()
        }

        binding.btnRestoreOriginal.setOnClickListener {
            showRestoreConfirmationDialog()
        }

        binding.btnEnableCatIcons.setOnClickListener {
            showEnableCatIconsDialog()
        }
    }

    private fun showWallpaperTargetDialog(wp: CatWallpaper) {
        val options = arrayOf(
            "Apply to Home Screen",
            "Apply to Lock Screen",
            "Apply to Home & Lock"
        )
        MaterialAlertDialogBuilder(this)
            .setTitle(wp.name)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> applyWallpaperAndUpdate(wp, applyHome = true, applyLock = false)
                    1 -> applyWallpaperAndUpdate(wp, applyHome = false, applyLock = true)
                    2 -> applyWallpaperAndUpdate(wp, applyHome = true, applyLock = true)
                }
            }
            .show()
    }

    private fun applyWallpaperAndUpdate(wp: CatWallpaper, applyHome: Boolean, applyLock: Boolean) {
        val homeApplied = !applyHome ||
            WallpaperHelper.applyWallpaper(this, wp.drawableRes, applyHome = true, applyLock = false)
        val lockApplied = !applyLock ||
            WallpaperHelper.applyWallpaper(this, wp.drawableRes, applyHome = false, applyLock = true)

        if (applyHome && homeApplied) {
            selectedHomeWp = wp
            prefs.activeHomeWallpaperId = wp.id
        }
        if (applyLock && lockApplied) {
            selectedLockWp = wp
            prefs.activeLockWallpaperId = wp.id
        }
        if (homeApplied && lockApplied) {
            prefs.isThemeApplied = true
            toast(getString(R.string.wallpaper_applied_toast))
        } else {
            toast(getString(R.string.wallpaper_error_toast))
        }
        restoreSelectedPreviewState()
    }

    private fun showEnableCatIconsDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Enable cat icons")
            .setMessage(
                "1. Open your launcher's settings.\n" +
                    "2. Find Icon Pack, Icon Style, or Themes.\n" +
                    "3. Select PURRFECT.\n\n" +
                    "Your launcher must support icon packs. Apps not included in the pack keep their original icons."
            )
            .setPositiveButton("Open Settings") { _, _ ->
                LauncherGuideHelper.openIconPackSettings(this)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showApplyThemeDialog() {
        val dialogBinding = DialogApplyThemeBinding.inflate(layoutInflater)
        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogBinding.root)
            .create()

        dialogBinding.btnApplyBoth.setOnClickListener {
            val okHome = WallpaperHelper.applyWallpaper(this, selectedHomeWp.drawableRes, true, false)
            val okLock = WallpaperHelper.applyWallpaper(this, selectedLockWp.drawableRes, false, true)
            if (okHome && okLock) {
                prefs.isThemeApplied = true
                restoreSelectedPreviewState()
                toast(getString(R.string.wallpaper_applied_toast))
            } else {
                toast(getString(R.string.wallpaper_error_toast))
            }
            dialog.dismiss()
        }

        dialogBinding.btnApplyHomeOnly.setOnClickListener {
            val ok = WallpaperHelper.applyWallpaper(this, selectedHomeWp.drawableRes, true, false)
            if (ok) {
                prefs.isThemeApplied = true
                restoreSelectedPreviewState()
                toast(getString(R.string.wallpaper_applied_toast))
            } else {
                toast(getString(R.string.wallpaper_error_toast))
            }
            dialog.dismiss()
        }

        dialogBinding.btnApplyLockOnly.setOnClickListener {
            val ok = WallpaperHelper.applyWallpaper(this, selectedLockWp.drawableRes, false, true)
            if (ok) {
                prefs.isThemeApplied = true
                restoreSelectedPreviewState()
                toast(getString(R.string.wallpaper_applied_toast))
            } else {
                toast(getString(R.string.wallpaper_error_toast))
            }
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showRestoreConfirmationDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Restore Original Appearance?")
            .setMessage(
                "This clears PURRFECT Home & Lock wallpapers back to Android system defaults. " +
                    "To revert icons or widgets, switch your launcher's icon pack back to System Default and remove widgets from your home screen."
            )
            .setPositiveButton("Restore") { _, _ ->
                val ok = WallpaperHelper.restoreDefaultWallpapers(this)
                if (ok) {
                    prefs.reset()
                    restoreSelectedPreviewState()
                    toast(getString(R.string.restore_success_toast))
                } else {
                    toast("Could not reset wallpapers automatically on this device.")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showIconPreviewDialog(icon: CatIconItem) {
        val dialogBinding = DialogIconPreviewBinding.inflate(layoutInflater)
        dialogBinding.ivDialogIcon.setImageResource(icon.drawableRes)
        dialogBinding.tvDialogIconName.text = icon.appName
        dialogBinding.tvDialogIconPackage.text =
            "Mapped component:\n${icon.packageHint}\n\nApply via a compatible launcher's Icon Pack settings."

        MaterialAlertDialogBuilder(this)
            .setView(dialogBinding.root)
            .setPositiveButton("Done", null)
            .show()
    }

    private fun handleSetupAction(step: SetupStep) {
        when (step.actionType) {
            SetupActionType.HOME_SETTINGS -> LauncherGuideHelper.openHomeSettings(this)
            SetupActionType.DISPLAY_SETTINGS -> LauncherGuideHelper.openDisplaySettings(this)
            SetupActionType.LOCK_SECURITY_SETTINGS -> LauncherGuideHelper.openLockScreenSettings(this)
            SetupActionType.WIDGET_TIP -> {
                MaterialAlertDialogBuilder(this)
                    .setTitle("Add PURRFECT Widgets")
                    .setMessage(
                        "1. Return to your Android Home Screen.\n" +
                            "2. Long-press any empty space.\n" +
                            "3. Tap Widgets → scroll to PURRFECT.\n" +
                            "4. Drag the Cat Clock, Paw Deco, or Folder Card onto your screen."
                    )
                    .setPositiveButton("Got it", null)
                    .show()
            }
        }
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
