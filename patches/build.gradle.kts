group = "io.github.kael22"

patches {
    about {
        name = "Kael Patches"
        description = "Universal patches for Kael's apps"
        source = "https://github.com/KaelY22/kael-patches"
        author = "Kael"
        contact = ""
        website = ""
        license = "GPLv3"
    }
}

tasks {
    build { dependsOn("buildAndroid") }
}
