plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

android {

    namespace = "com.example.janaushadhifinder"

    compileSdk = 34

    defaultConfig {

        applicationId =
            "com.example.janaushadhifinder"

        minSdk = 24
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"
    }
    testOptions {
        unitTests.isReturnDefaultValues = true
    }

    buildTypes {

        release {

            isMinifyEnabled = false
        }
    }

    compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_17

        targetCompatibility =
            JavaVersion.VERSION_17
    }

    kotlinOptions {

        jvmTarget = "17"
    }

    buildFeatures {

        compose = true
    }

    composeOptions {

        kotlinCompilerExtensionVersion =
            "1.5.14"
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")

    androidTestImplementation(
        "androidx.test.ext:junit:1.1.5"
    )

    androidTestImplementation(
        "androidx.test.espresso:espresso-core:3.5.1"
    )

    implementation("com.google.maps.android:maps-compose:4.3.0")

    implementation(
        "androidx.core:core-ktx:1.13.1"
    )

    implementation(
        "androidx.lifecycle:lifecycle-runtime-ktx:2.8.3"
    )

    implementation(
        "androidx.activity:activity-compose:1.9.0"
    )

    implementation(
        platform(
            "androidx.compose:compose-bom:2024.06.00"
        )
    )

    implementation(
        "androidx.compose.ui:ui"
    )

    implementation("io.coil-kt:coil-compose:2.7.0")

    implementation(
        "androidx.compose.ui:ui-graphics"
    )

    implementation(
        "androidx.compose.ui:ui-tooling-preview"
    )

    implementation(
        "androidx.compose.material3:material3"
    )

    implementation(
        "androidx.compose.material:material-icons-extended"
    )

    implementation(
        "androidx.navigation:navigation-compose:2.7.7"
    )
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")

    implementation("com.google.zxing:core:3.5.3")

    implementation("com.google.android.libraries.places:places:3.5.0")

    implementation(
        platform(
            "com.google.firebase:firebase-bom:33.1.2"
        )
    )

    implementation(
        "com.google.firebase:firebase-auth-ktx"
    )

    implementation(
        "com.google.firebase:firebase-firestore-ktx"
    )

    debugImplementation(
        "androidx.compose.ui:ui-tooling"
    )

    debugImplementation(
        "androidx.compose.ui:ui-test-manifest"

    )
    implementation(
        "com.google.android.gms:play-services-maps:19.0.0"
    )

    implementation(
        "com.google.android.gms:play-services-location:21.3.0"
    )
    implementation(
        "com.google.maps.android:maps-compose:4.4.1"
    )
    implementation(
        "com.google.android.gms:play-services-location:21.3.0"
    )
}