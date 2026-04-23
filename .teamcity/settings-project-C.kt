// Eric: Consider this whole file is then added as part of Git review.
// During the teamcity pipeline run of the review builds, all contents
// of this file are then generated in a "auto-genrated" project by
// teamcity itself.

package com.ci.teamcity.demant.projectc

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.triggers.vcs
import jetbrains.buildServer.configs.kotlin.BuildTypeSettings

version = "2025.11"

val generatedLeafCount = 3

val generatedLeafBuilds = (1..generatedLeafCount).map { index ->
    BuildType {
        id("Generated_Leaf_$index")
        name = "Generated Leaf $index"

        vcs {
            root(DslContext.settingsRoot)
        }

        steps {
            script {
                name = "Show revision"
                scriptContent = """
                    echo "Leaf build $index"
                    echo "Build VCS number: %build.vcs.number%"
                """.trimIndent()
            }
        }
    }
}

val compositeC = BuildType {
    id("Composite_C")
    name = "Composite C"
    type = BuildTypeSettings.Type.COMPOSITE

    vcs {
        root(DslContext.settingsRoot)
    }

    dependencies {
        generatedLeafBuilds.forEach { leaf ->
            snapshot(leaf) {
                reuseBuilds = ReuseBuilds.NO
            }
        }
    }
}
