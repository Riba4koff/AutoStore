plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.serialization.plugin)
    alias(libs.plugins.ksp.plugin)
    alias(libs.plugins.compose.compiler)
    kotlin("plugin.parcelize")
}

android {
    namespace = "ru.redmachine.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.redmachine.android"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.5"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    //------------------------------- SYSTEM UI CONTROLLER------------------------------------------
    implementation(libs.system.ui.controller)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- SPLASH SCREEN --------------------------------------------
    implementation(libs.androidx.splash.screen)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- ANDROIDX -------------------------------------------------
    implementation(libs.androidx.core.ktx)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- ROOM -----------------------------------------------------
    implementation(libs.room.ktx)
    implementation(libs.room.runtime)
    implementation(libs.volley)
    implementation(libs.places)
    ksp(libs.room.compiler)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- LIFECYCLE ------------------------------------------------
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.runtime.compose)
    //----------------------------------------------------------------------------------------------

    //----------------------------------------------------------------------------------------------
    implementation(libs.androidx.junit)
    implementation(libs.androidx.espresso.core)
    //----------------------------------------------------------------------------------------------

    //--------------------------------------- UI ---------------------------------------------------
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.ui.test.manifest)
    implementation(libs.androidx.ui.test.junit4)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- MATERIAL 3 -----------------------------------------------
    implementation(libs.androidx.material3)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- LIFECYCLE VIEWMODEL COMPOSE ------------------------------
    implementation(libs.lifecycle.viewmodel.compose)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- ACTIVITY COMPOSE -----------------------------------------
    implementation(libs.androidx.activity.compose)
    //----------------------------------------------------------------------------------------------

    //----------------------------------- COMPOSE --------------------------------------------------
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.compose)
    implementation(libs.compose.ui.graphics)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.compose.material)
    debugImplementation(libs.compose.ui.tooling)
    debugImplementation(libs.compose.ui.test.manifest)
    implementation(libs.material.icons.extended)
    testImplementation(libs.junit)
    androidTestImplementation(libs.compose.ui.test.junit4)
    //----------------------------------------------------------------------------------------------

    //--------------------------------------- Navigation -------------------------------------------
    implementation(libs.compose.navigation)
    //----------------------------------------------------------------------------------------------

    //--------------------------------------- Koin -------------------------------------------------
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.android.compat)
    //----------------------------------------------------------------------------------------------

    //------------------------------------- Async Images -------------------------------------------
    implementation(libs.coil.compose)
    //----------------------------------------------------------------------------------------------

    //---------------------------------------- Either ----------------------------------------------
    implementation(libs.arrow.core)
    implementation(libs.arrow.fx.coroutines)
    implementation(libs.arrow.optics)
    ksp(libs.arrow.optics.ksp.plugin)
    //----------------------------------------------------------------------------------------------

    //----------------------------------------  Ktor  ----------------------------------------------
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.cio)
    implementation(libs.ktor.client.java)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.android)
    implementation(libs.ktor.client.serialization)
    implementation(libs.ktor.client.websockets)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.auth)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    //----------------------------------------------------------------------------------------------

    //-----------------------------------    Data Store   ------------------------------------------
    implementation(libs.datastore.core)
    implementation(libs.datastore.preferences)
    implementation(libs.datastore)

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)
    //----------------------------------------------------------------------------------------------

    implementation(libs.material.icons.core)
    //----------------------------------------------------------------------------------------------

    //-----------------------------------   KOTLINX.SERIALIZATION   --------------------------------
    implementation(libs.kotlinx.serialization.core)
    implementation(libs.kotlinx.serialization.json)
    //----------------------------------------------------------------------------------------------

    //-----------------------------------   Kotlinx Datetime   -------------------------------------
    implementation(libs.kotlinx.datetime)
    //----------------------------------------------------------------------------------------------

    implementation(libs.compose.video)
    implementation(libs.androidx.media3.session)
    implementation(libs.media3.ui)

    //-----------------------------------   Reorderable   ------------------------------------------
    implementation(libs.reorderable)
    //----------------------------------------------------------------------------------------------

    //-------------------------------------   Shimmer   --------------------------------------------
    implementation(libs.shimmer)
    //----------------------------------------------------------------------------------------------
}
