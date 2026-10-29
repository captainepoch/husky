/*
 * Husky -- A Pleroma client for Android
 *
 * Copyright (C) 2022  The Husky Developers
 * Copyright (C) 2017  Andrew Dawson
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.keylesspalace.tusky.db

import androidx.room.Dao
import androidx.room.Query
import io.reactivex.Observable

/**
 * DAO to fetch and update toots in the DB.
 */
@Dao
interface TootDao {

    @Query("SELECT * FROM TootEntity ORDER BY uid DESC")
    fun loadAll(): List<TootEntity>

    @Query("DELETE FROM TootEntity WHERE uid = :uid")
    fun delete(uid: Int): Int

    // Returns null when no toot matches the given uid
    @Query("SELECT * FROM TootEntity WHERE uid = :uid")
    fun find(uid: Int): TootEntity?

    @Query("SELECT COUNT(*) FROM TootEntity")
    fun savedTootCount(): Observable<Int>
}
