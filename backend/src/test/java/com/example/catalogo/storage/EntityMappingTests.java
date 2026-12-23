package com.example.catalogo.storage;

import com.example.catalogo.authentication.model.User;
import com.example.catalogo.authentication.model.UserRoles;
import com.example.catalogo.media.book.Book;
import com.example.catalogo.media.game.Game;
import com.example.catalogo.media.game.GamePlatform;
import com.example.catalogo.media.game.Platform;
import com.example.catalogo.media.genre.Genre;
import com.example.catalogo.media.genre.MediaGenre;
import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.movie.Movie;
import com.example.catalogo.media.person.MediaPerson;
import com.example.catalogo.media.person.Person;
import com.example.catalogo.media.series.Episode;
import com.example.catalogo.media.series.Series;
import com.example.catalogo.media.song.Song;
import com.example.catalogo.media.streaming.MediaAvailability;
import com.example.catalogo.media.streaming.StreamingService;
import com.example.catalogo.notification.model.Notification;
import com.example.catalogo.social.follow.Follow;
import com.example.catalogo.social.group.Group;
import com.example.catalogo.social.group.GroupMedia;
import com.example.catalogo.social.group.GroupMember;
import com.example.catalogo.social.group.GroupPerson;
import com.example.catalogo.social.group.GroupRole;
import com.example.catalogo.social.library.LibraryStatus;
import com.example.catalogo.social.library.Rating;
import com.example.catalogo.social.library.UserMediaLibrary;
import com.example.catalogo.social.post.Comment;
import com.example.catalogo.social.post.Post;
import com.example.catalogo.social.post.PostMedia;
import com.example.catalogo.social.post.Reaction;
import com.example.catalogo.storage.authentication.UserRepository;
import com.example.catalogo.storage.media.*;
import com.example.catalogo.storage.notification.NotificationRepository;
import com.example.catalogo.storage.social.*;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@ActiveProfiles("test")
class EntityMappingTests {

    @Autowired EntityManager entityManager;
    @Autowired UserRepository userRepository;
    @Autowired MediaItemRepository mediaItemRepository;
    @Autowired MovieRepository movieRepository;
    @Autowired SeriesRepository seriesRepository;
    @Autowired EpisodeRepository episodeRepository;
    @Autowired SongRepository songRepository;
    @Autowired BookRepository bookRepository;
    @Autowired GameRepository gameRepository;
    @Autowired PlatformRepository platformRepository;
    @Autowired GamePlatformRepository gamePlatformRepository;
    @Autowired PersonRepository personRepository;
    @Autowired GenreRepository genreRepository;
    @Autowired StreamingServiceRepository streamingServiceRepository;
    @Autowired MediaPersonRepository mediaPersonRepository;
    @Autowired MediaGenreRepository mediaGenreRepository;
    @Autowired MediaAvailabilityRepository mediaAvailabilityRepository;
    @Autowired PostRepository postRepository;
    @Autowired PostMediaRepository postMediaRepository;
    @Autowired CommentRepository commentRepository;
    @Autowired ReactionRepository reactionRepository;
    @Autowired RatingRepository ratingRepository;
    @Autowired UserMediaLibraryRepository userMediaLibraryRepository;
    @Autowired FollowRepository followRepository;
    @Autowired GroupRepository groupRepository;
    @Autowired GroupMemberRepository groupMemberRepository;
    @Autowired GroupMediaRepository groupMediaRepository;
    @Autowired GroupPersonRepository groupPersonRepository;
    @Autowired NotificationRepository notificationRepository;

    @Test
    @DisplayName("Should persist all media entities and relationships from Data Modeling")
    void shouldPersistMediaEntitiesAndRelationships() {
        MediaItem movieItem = createMediaItem("Inception", MediaType.MOVIE, 2010);
        Movie movie = new Movie();
        movie.setMediaItem(movieItem);
        movie.setDurationMinutes(148);
        movieRepository.save(movie);

        MediaItem seriesItem = createMediaItem("Dark", MediaType.SERIES, 2017);
        Series series = new Series();
        series.setMediaItem(seriesItem);
        series.setTotalSeasons(3);
        series.setTotalEpisodes(26);
        series = seriesRepository.save(series);

        Episode episode = new Episode();
        episode.setSeries(series);
        episode.setSeasonNumber(1);
        episode.setEpisodeNumber(1);
        episode.setTitle("Secrets");
        episode.setReleaseDate(LocalDate.of(2017, 12, 1));
        episode.setDurationMinutes(51);
        episodeRepository.save(episode);

        MediaItem songItem = createMediaItem("Time", MediaType.SONG, 2010);
        Song song = new Song();
        song.setMediaItem(songItem);
        song.setDurationSeconds(275);
        song.setStudio("AIR Studios");
        song.setProducer("Hans Zimmer");
        songRepository.save(song);

        MediaItem bookItem = createMediaItem("Dune", MediaType.BOOK, 1965);
        Book book = new Book();
        book.setMediaItem(bookItem);
        book.setPageCount(412);
        book.setIsbn("978-0441172719");
        bookRepository.save(book);

        MediaItem gameItem = createMediaItem("Elden Ring", MediaType.GAME, 2022);
        Game game = new Game();
        game.setMediaItem(gameItem);
        game.setDeveloper("FromSoftware");
        game.setPublisher("Bandai Namco");
        game = gameRepository.save(game);

        Platform pc = new Platform();
        pc.setName("PC");
        pc.setManufacturer("Various");
        pc.setPlatformType("PC");
        pc = platformRepository.save(pc);

        gamePlatformRepository.save(new GamePlatform(game, pc, LocalDate.of(2022, 2, 25)));

        Person director = new Person();
        director.setName("Christopher Nolan");
        director.setNationality("British");
        director = personRepository.save(director);

        Genre sciFi = genreRepository.save(new Genre("Sci-Fi"));

        StreamingService max = new StreamingService();
        max.setName("Max");
        max.setUrl("https://www.max.com");
        max = streamingServiceRepository.save(max);

        mediaPersonRepository.save(new MediaPerson(movieItem, director, "Director"));
        mediaGenreRepository.save(new MediaGenre(movieItem, sciFi));
        mediaAvailabilityRepository.save(new MediaAvailability(movieItem, max, "https://www.max.com/inception"));

        entityManager.flush();
        entityManager.clear();

        assertThat(movieRepository.findById(movieItem.getId())).isPresent();
        assertThat(episodeRepository.findBySeriesMediaItemIdOrderBySeasonNumberAscEpisodeNumberAsc(seriesItem.getId()))
                .hasSize(1);
        assertThat(bookRepository.findByIsbn("978-0441172719")).isPresent();
        assertThat(songRepository.findById(songItem.getId())).isPresent();
        assertThat(gamePlatformRepository.findByIdPlatformId(pc.getId())).hasSize(1);
        assertThat(mediaPersonRepository.findByIdMediaItemId(movieItem.getId())).hasSize(1);
        assertThat(mediaGenreRepository.findByIdMediaItemId(movieItem.getId())).hasSize(1);
        assertThat(mediaAvailabilityRepository.findByIdMediaItemId(movieItem.getId())).hasSize(1);
    }

    @Test
    @DisplayName("Should persist social, user, group, and notification entities")
    void shouldPersistSocialAndNotificationEntities() {
        User alice = userRepository.save(new User("alice", "alice@catmidas.dev", "hash-1", UserRoles.USER));
        User bob = userRepository.save(new User("bob", "bob@catmidas.dev", "hash-2", UserRoles.ADMIN));
        MediaItem movieItem = createMediaItem("Interstellar", MediaType.MOVIE, 2014);

        Person actor = new Person();
        actor.setName("Matthew McConaughey");
        actor = personRepository.save(actor);

        Post post = new Post();
        post.setUser(alice);
        post.setContent("Just watched Interstellar!");
        post = postRepository.save(post);

        postMediaRepository.save(new PostMedia(post, movieItem));

        Comment comment = new Comment();
        comment.setPost(post);
        comment.setUser(bob);
        comment.setContent("Masterpiece!");
        commentRepository.save(comment);

        Reaction reaction = new Reaction();
        reaction.setPost(post);
        reaction.setUser(bob);
        reaction.setType("LIKE");
        reactionRepository.save(reaction);

        Rating rating = new Rating();
        rating.setUser(alice);
        rating.setMediaItem(movieItem);
        rating.setScore(new BigDecimal("9.5"));
        ratingRepository.save(rating);

        UserMediaLibrary libraryEntry = new UserMediaLibrary(alice, movieItem, LibraryStatus.COMPLETED);
        libraryEntry.setPersonalRating(new BigDecimal("9.5"));
        libraryEntry.setNotes("Amazing soundtrack");
        userMediaLibraryRepository.save(libraryEntry);

        followRepository.save(new Follow(alice, bob));

        Group group = new Group();
        group.setName("Sci-Fi Fans");
        group.setKind("COMMUNITY");
        group.setDescription("All things sci-fi");
        group.setCreatedBy(alice);
        group = groupRepository.save(group);

        groupMemberRepository.save(new GroupMember(group, alice, GroupRole.OWNER));
        groupMediaRepository.save(new GroupMedia(group, movieItem));
        groupPersonRepository.save(new GroupPerson(group, actor));

        Notification notification = new Notification();
        notification.setUser(bob);
        notification.setType("NEW_FOLLOWER");
        notification.setReferenceId(alice.getId());
        notificationRepository.save(notification);

        entityManager.flush();
        entityManager.clear();

        assertThat(postRepository.findByUserIdOrderByCreatedAtDesc(alice.getId())).hasSize(1);
        assertThat(commentRepository.findByPostIdOrderByCreatedAtAsc(post.getId())).hasSize(1);
        assertThat(reactionRepository.findByPostIdAndUserId(post.getId(), bob.getId())).isPresent();
        assertThat(ratingRepository.findByUserIdAndMediaItemId(alice.getId(), movieItem.getId())).isPresent();
        assertThat(userMediaLibraryRepository.findByIdUserIdAndStatus(alice.getId(), LibraryStatus.COMPLETED)).hasSize(1);
        assertThat(followRepository.findByIdFollowerId(alice.getId())).hasSize(1);
        assertThat(groupMemberRepository.findByIdGroupId(group.getId())).hasSize(1);
        assertThat(groupMediaRepository.findByIdGroupId(group.getId())).hasSize(1);
        assertThat(groupPersonRepository.findByIdGroupId(group.getId())).hasSize(1);
        assertThat(notificationRepository.findByUserIdAndIsReadOrderByCreatedAtDesc(bob.getId(), false)).hasSize(1);
    }

    @Test
    @DisplayName("Should reject self-follow via database check constraint")
    void shouldRejectSelfFollow() {
        User alice = userRepository.save(new User("alice_self", "alice_self@catmidas.dev", "hash", UserRoles.USER));
        entityManager.flush();

        assertThatThrownBy(() -> followRepository.saveAndFlush(new Follow(alice, alice)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    private MediaItem createMediaItem(String title, MediaType type, Integer releaseYear) {
        MediaItem item = new MediaItem();
        item.setTitle(title);
        item.setMediaType(type);
        item.setReleaseYear(releaseYear);
        return mediaItemRepository.save(item);
    }
}
