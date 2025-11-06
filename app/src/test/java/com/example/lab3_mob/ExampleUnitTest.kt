package com.example.lab3_mob

import org.junit.Test
import org.junit.Assert.*
import com.example.lab3_mob.model.*

/**
 * Unit tests for Movie application
 */
class ExampleUnitTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testMovieCreation() {
        val movie = MovieItem(
            id = 1,
            title = "Тестовый фильм",
            type = ContentType.MOVIE,
            status = WatchStatus.WANT_TO_WATCH
        )

        assertEquals("Тестовый фильм", movie.title)
        assertEquals(ContentType.MOVIE, movie.type)
        assertEquals(WatchStatus.WANT_TO_WATCH, movie.status)
        assertEquals(0, movie.rating)
        assertEquals("", movie.review)
    }

    @Test
    fun testMovieStatusChange() {
        val movie = MovieItem(
            id = 1,
            title = "Тестовый фильм",
            type = ContentType.MOVIE,
            status = WatchStatus.WANT_TO_WATCH
        )

        val updatedMovie = movie.copy(status = WatchStatus.WATCHED)

        assertEquals(WatchStatus.WATCHED, updatedMovie.status)
        assertEquals(movie.title, updatedMovie.title)
        assertEquals(movie.type, updatedMovie.type)
    }

    @Test
    fun testMovieTypeChange() {
        val movie = MovieItem(
            id = 1,
            title = "Тестовый сериал",
            type = ContentType.MOVIE,
            status = WatchStatus.WANT_TO_WATCH
        )

        val updatedMovie = movie.copy(type = ContentType.SERIES)

        assertEquals(ContentType.SERIES, updatedMovie.type)
        assertEquals(movie.title, updatedMovie.title)
        assertEquals(movie.status, updatedMovie.status)
    }

    @Test
    fun testMovieWithRatingAndReview() {
        val movie = MovieItem(
            id = 1,
            title = "Фильм с оценкой",
            type = ContentType.MOVIE,
            status = WatchStatus.WATCHED,
            rating = 5,
            review = "Отличный фильм!"
        )

        assertEquals(5, movie.rating)
        assertEquals("Отличный фильм!", movie.review)
    }

    @Test
    fun testEmptyMovieTitle() {
        val movie = MovieItem(
            id = 1,
            title = "",
            type = ContentType.MOVIE,
            status = WatchStatus.WANT_TO_WATCH
        )

        assertTrue(movie.title.isEmpty())
    }

    @Test
    fun testMovieEquality() {
        val movie1 = MovieItem(1, "Фильм", ContentType.MOVIE, WatchStatus.WANT_TO_WATCH)
        val movie2 = MovieItem(1, "Фильм", ContentType.MOVIE, WatchStatus.WANT_TO_WATCH)
        val movie3 = MovieItem(2, "Другой фильм", ContentType.MOVIE, WatchStatus.WANT_TO_WATCH)

        assertEquals(movie1, movie2)
        assertNotEquals(movie1, movie3)
    }

    @Test
    fun testMovieContentTypeValues() {
        assertEquals(2, ContentType.values().size)
        assertTrue(ContentType.values().contains(ContentType.MOVIE))
        assertTrue(ContentType.values().contains(ContentType.SERIES))
    }

    @Test
    fun testMovieWatchStatusValues() {
        assertEquals(2, WatchStatus.values().size)
        assertTrue(WatchStatus.values().contains(WatchStatus.WANT_TO_WATCH))
        assertTrue(WatchStatus.values().contains(WatchStatus.WATCHED))
    }
}