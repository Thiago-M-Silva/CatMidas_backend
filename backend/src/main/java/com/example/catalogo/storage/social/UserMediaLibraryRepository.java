package com.example.catalogo.storage.social;

import com.example.catalogo.social.library.LibraryStatus;
import com.example.catalogo.social.library.UserMediaLibrary;
import com.example.catalogo.social.library.UserMediaLibraryId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserMediaLibraryRepository extends JpaRepository<UserMediaLibrary, UserMediaLibraryId> {

    List<UserMediaLibrary> findByIdUserId(Long userId);

    List<UserMediaLibrary> findByIdUserIdAndStatus(Long userId, LibraryStatus status);
}
