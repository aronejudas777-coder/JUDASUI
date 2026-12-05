package com.judasui.hook;

import android.util.Log;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam;
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam;

public final class Entry extends XposedModule {

    private static final String TAG = "JUDASUI";

    @Override
    public void onModuleLoaded(ModuleLoadedParam param) {
        Log.i(TAG, "JUDASUI loaded into process. Framework: "
                + getFrameworkName() + " " + getFrameworkVersion());
    }

    @Override
    public void onPackageReady(PackageReadyParam param) {
        if ("com.android.systemui".equals(param.getPackageName())) {
            Log.i(TAG, "SUCCESS: SystemUI package is ready. JUDASUI connected.");
        }
    }
}
