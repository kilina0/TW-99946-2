import jetbrains.buildServer.configs.kotlin.*
import com.ci.teamcity.demant.projectb.*
import com.ci.teamcity.demant.projectc.*

version = "2025.11"

project {
    subProject {
        id("GitReviewVerification")
        name = "Git Review Verification"

        buildType(buildA)
        buildType(buildB)
    }

    subProject {
        id("ProjectC")
        name = "Project C"

        generatedLeafBuilds.forEach { buildType(it) }
        buildType(compositeC)
    }
}
