package com.ci.teamcity.demant.projectb

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.triggers.vcs

object buildA : BuildType({
    name = "Build A"

    type = BuildTypeSettings.Type.COMPOSITE

    vcs {
        root(DslContext.settingsRoot)
    }

    triggers {
        vcs {
            enabled = true
            enableQueueOptimization = false
        }
    }

    dependencies {
        snapshot(buildB) {
            onDependencyCancel = FailureAction.ADD_PROBLEM
        }
    }

    steps {
        script {
            name = "Print Git SHA"
            scriptContent = """
                echo "Build VCS number: %build.vcs.number%"
            """.trimIndent()
        }
    }
})

object buildB : BuildType({
    name = "Build B"

    vcs {
        root(DslContext.settingsRoot)
    }

    steps {
        script {
            name = "Print Git SHA"
            scriptContent = """
                echo "Build VCS number: %build.vcs.number%"
            """.trimIndent()
        }
    }
})
