/*
 *  Copyright (C) 2022-2023. Maximilian Keppeler (https://www.maxkeppeler.com)
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.maxkeppeler.sheets.calendar.utils

import com.maxkeppeler.sheets.calendar.models.CalendarConfig
import com.maxkeppeler.sheets.calendar.models.CalendarStyle
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.DayOfWeek
import java.time.LocalDate
import java.util.Locale

class FirstDayOfWeekTest {

    private val firstOfNovember2026 = LocalDate.of(2026, 11, 1)

    @Test
    fun monthViewStartsOnMondayByDefault() {
        assertEquals(6, calcCalendarData(CalendarConfig(), firstOfNovember2026).offsetStart)
    }

    @Test
    fun monthViewFollowsFirstDayOfWeek() {
        val sunday = CalendarConfig(firstDayOfWeek = DayOfWeek.SUNDAY)
        assertEquals(0, calcCalendarData(sunday, firstOfNovember2026).offsetStart)
        assertEquals(2, calcCalendarData(sunday, LocalDate.of(2026, 12, 1)).offsetStart)
    }

    @Test
    fun weekViewKeepsMonday() {
        val config = CalendarConfig(style = CalendarStyle.WEEK, firstDayOfWeek = DayOfWeek.SUNDAY)
        assertEquals(DayOfWeek.MONDAY, config.gridFirstDayOfWeek)
    }

    @Test
    fun weekdayLabelsStartOnFirstDayOfWeek() {
        val labels = getDayOfWeekLabels(Locale.ENGLISH, DayOfWeek.SUNDAY)
        assertEquals(DayOfWeek.values().toList().size, labels.size)
        assertEquals(DayOfWeek.SUNDAY, labels.keys.first())
        assertEquals(DayOfWeek.SATURDAY, labels.keys.last())
    }
}
