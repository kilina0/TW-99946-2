package com.ci.teamcity.demant.projectb

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.triggers.vcs
import jetbrains.buildServer.configs.kotlin.BuildTypeSettings
import jetbrains.buildServer.configs.kotlin.FailureAction

import com.ci.teamcity.demant.projectc.compositeC

val buildB = BuildType {
    id("Build_B")
    name = "Build B"

    vcs {
        root(DslContext.settingsRoot)
    }

    steps {
        script {
            name = "Show revision"
            scriptContent = """
                echo "B revision: %build.vcs.number%"
            """.trimIndent()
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
            branchFilter = ""
            enableQueueOptimization = false
        }
    }

    dependencies {
        snapshot(buildB) {
            reuseBuilds = ReuseBuilds.NO
        }
        snapshot(compositeC) {
            onDependencyCancel = FailureAction.ADD_PROBLEM
        }
    }
}
