// Eric: This file simulates our topic level project
package com.ci.teamcity.demant

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.triggers.vcs
import jetbrains.buildServer.configs.kotlin.BuildTypeSettings

import com.ci.teamcity.demant.projectb.*
import com.ci.teamcity.demant.projectc.*

version = "2025.11"


project {
    name = "Project A (Top Level)"

    // Eric: this is Project B, it is part of existing pipeline prior to a
    // "Merge Request" / "Pull Request" / "Gerrit Change" etc.
    subProject {
        name = "Git Review Verification"

        buildType(buildA)
        buildType(buildB)
    }
}
