package com.ci.teamcity.demant.projectb

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.triggers.vcs
import jetbrains.buildServer.configs.kotlin.BuildTypeSettings
import jetbrains.buildServer.configs.kotlin.FailureAction

version = "2025.11"

val buildB = BuildType {
    id("Build_B")
    name = "Build B"

    vcs {
        root(DslContext.settingsRoot)
    }

    steps {
        script {
            name = "Show revision"
            scriptContent = """echo "B revision: %build.vcs.number%""""
        }
    }
}

val buildA = BuildType {
    id("Build_A")
    name = "Build A"

    type = BuildTypeSettings.Type.COMPOSITE

    vcs {
        root(DslContext.settingsRoot)
    }

    triggers {
        vcs {
        // Eric: in the concrete case it is a Gerrit Repo, therefore we have:
        // branchFilter = "+:${DslContext.projectName}/changes/*"
        // However we don't immediate think that particular git frontend here is relevant.
        // We expect that they shall all have the same (mis)behavior, not just limited to Gerrit.
           branchFilter = ""
           enableQueueOptimization = false
        }
    }

    steps {
        script {
            name = "Show revision"
            scriptContent = """echo "A revision: %build.vcs.number%""""
        }
    }

    dependencies {
        snapshot(buildB) {
            reuseBuilds = ReuseBuilds.NO
            }
    }
}
