import jetbrains.buildServer.configs.kotlin.*
import com.ci.teamcity.demant.projectb.*

version = "2025.11"

project {
    subProject {
        id("GitReviewVerification")
        name = "Git Review Verification"

        buildType(buildA)
        buildType(buildB)
    }
}
