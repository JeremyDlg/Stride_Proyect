package com.stride.app.data.memory

import com.stride.app.domain.model.UserProfile
import com.stride.app.domain.repository.IProfileRepository

class MemoryDataRepository : IProfileRepository {
    private var profile: UserProfile? = null

    override fun getProfile(): UserProfile? {
        return profile
    }

    override fun saveProfile(profile: UserProfile) {
        this.profile = profile
    }

    override fun deleteProfile() {
        profile = null
    }
}
