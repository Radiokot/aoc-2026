plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

dependencies {
    implementation("io.ksmt:ksmt-core:0.6.4")
    implementation("io.ksmt:ksmt-z3:0.6.4")
}
