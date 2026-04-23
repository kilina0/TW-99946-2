package com.ci.teamcity.demant

import jetbrains.buildServer.configs.kotlin.*
import com.ci.teamcity.demant.projectb.*

version = "2025.11"

project {
    name = "Project A (Top Level)"

    subProject {
        name = "Git Review Verification"

        buildType(buildA)
        buildType(buildB)
    }
}
