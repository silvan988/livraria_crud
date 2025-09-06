// build.gradle.kts (Module: app)

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt") // Necessário para o processador de anotações do Room
    id("org.jetbrains.kotlin.plugin.compose") // Plugin do Compilador Compose
}

android {
    namespace = "com.example.livraria_crud" // <<<<<<<<<<<<<<<< Mude para o seu pacote
    compileSdk = 34

    composeOptions {
        // A versão do compilador aqui (ex: "1.5.1") deve ser compatível
        // com sua versão do Kotlin e do Compose BOM.
        // O Android Studio geralmente ajuda a sugerir a versão correta.
        kotlinCompilerExtensionVersion = "1.5.1" // Verifique sua versão
    }


    defaultConfig {
        applicationId = "com.example.livraria_crud" // <<<<<<<<<<<<<<<< Mude para o seu pacote
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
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
        kotlinCompilerExtensionVersion = "1.5.1" // Verifique a versão mais recente compatível
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // AndroidX Core
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation(platform("androidx.compose:compose-bom:2024.06.00")) // Versão mais recente do Compose BOM
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.3") // ViewModel para Compose

    // Componentes do Room   ***   ESTES TRÊS DEVE ESTAR NA MESMA VERSÃO   ***
    implementation("androidx.room:room-runtime:2.7.2")
    kapt("androidx.room:room-compiler:2.7.2") // Processador de anotações
    implementation("androidx.room:room-ktx:2.7.2") // Extensões Kotlin para Room

    // Navigation Compose
    implementation("androidx.navigation:navigation-compose:2.8.0-beta02") // Ou a versão estável mais recente

    // Para testes (já devem estar no template)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.06.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}