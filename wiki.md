# Documentação atualizada

# Introdução

## Overview

*Breve descrição do software, propósito e benefícios.*

CatMidas is a social web centered in different kinds of entertainment media. In CatMidas, the users can easily make comunnity around some media, artists or anything else. CatMidas is about the user’s interest, it’s a place for reach everything about some serie, movie, anime, game, etc. It will be possible because everything will be connected around the media. So if you like Harry Potter, CatMidas will provide you a community place for the books, movies, games and it’s music and you can enjoy one or multiple kinds of Harry Potter content.

## Documentation Objectives

Document explanations and how it will be helpful for users.

This doc aim to cover every detail of this project, it won’t register it’s decisions context only the actual project’s state, covering requirements, functionalities and tecnical aspects.  

# Requirements

## Functional Requirements

*Functionalities offered by the system (e.g., "The system should allow users to register an account").*

- **User Management:** The system should allow users to register, authenticate, manage their profiles, and configure their account settings.
- **Feed:** The system should provide a feed displaying posts, reviews, and activities from followed users and relevant pages.
- **User Profiles:** The system should allow users to create and customize profiles, view their activity history, and manage their media libraries.
- **Chat:** The system should allow users to exchange private messages.
- **Notification System:** The system should notify users about relevant activities, including new followers, interactions, messages, and page updates.
- **Social Connections:** The system should allow users to follow and unfollow other users. The architecture should support the future implementation of a friendship system if required.
- **Pages:** The system should allow users to discover and interact with thematic pages dedicated to specific topics, communities, or media franchises.
- **Posts and Interactions:** The system should allow users to create, edit, and delete posts, as well as like, comment on, and share content according to defined permissions.
- **Media Management:** The system should allow users to search for media works, maintain personal libraries, rate works, and record their consumption history.
- **Media Sharing and Recommendations:** The system should allow users to share media works and recommend them to other users.
- **AI-Powered Recommendations:** The system should provide personalized media recommendations based on available user preferences, activity, and interaction history.
- **Search:** The system should allow users to search for users, pages, posts, and media works.
- **Privacy and Moderation:** The system should allow users to manage content visibility and report inappropriate content. Authorized administrators should be able to review reports and moderate the platform.
- **Sharing Media:** The system should allow users to share posts, profiles or media to another message apps
- **Integration with other social medias:** The system should allow users to link their profiles from another social medias (Steam, Facebook, Discord, X, etc)

## Non-Functional Requirements

*Quality attributes and constraints, such as performance, security, scalability, and maintainability.*

- **Performance:** The system should provide responsive interactions and efficient API responses under the expected workload.
- **Security:** The system should enforce authentication and authorization, protect sensitive data, and validate incoming requests.
- **Scalability:** The architecture should support the gradual growth of users, content, and traffic without requiring a complete redesign.
- **Maintainability:** The codebase should follow consistent coding standards, separation of concerns, and modular design principles.
- **Testability:** The system should include automated unit and integration tests for critical business rules and application flows.
- **Reliability:** The system should handle application errors gracefully and prevent failures in one module from unnecessarily affecting unrelated modules.
- **Availability:** The deployment should be designed to minimize downtime and support recovery from common application or infrastructure failures.
- **Usability:** The user interface should provide consistent navigation and clear feedback across supported devices.
- **Compatibility:** The web application should support current major browsers, while the mobile application should target supported Android versions.
- **Observability:** The system should provide structured logs and appropriate monitoring capabilities to help diagnose errors and evaluate system behavior.
- **Documentation:** The system should maintain documentation for its architecture, APIs, development setup, and deployment procedures.
- **Privacy:** The system should respect user privacy preferences and restrict access to private information and content.
- **Deployment:** The application should support reproducible deployments through containerization and automated workflows.

## Business Requirements

*High-level objectives defined by stakeholders that explain the purpose and expected value of the system.*

- **Portfolio Development:** The project should demonstrate practical knowledge of software engineering, application architecture, testing, and deployment.
- **Progressive Evolution:** The system should evolve incrementally from a media catalog into a fully featured social platform.
- **Technical Demonstration:** The project should demonstrate the effective use of the Java and Spring ecosystem, modern frontend development, and mobile application development.
- **Community Building:** The platform should encourage users to discover media, share opinions, and connect with people who have similar interests.
- **Personalized Discovery:** The system should help users discover new media works through social interactions and personalized recommendations.
- **Extensibility:** The project should support the addition of new features and integrations without extensive changes to existing modules.
- **Production-Like Practices:** The project should follow development, testing, version control, documentation, and deployment practices representative of a real-world application.
- **Incremental Delivery:** Features should be prioritized according to their value, dependencies, and implementation complexity, allowing functional versions to be delivered progressively.

## Technical Requirements

*Technological constraints and implementation standards, including programming languages, frameworks, databases, and infrastructure.*

### Programming Languages

- **Java:** Primary language for backend development.
- **TypeScript:** Primary language for web frontend development.
- **Kotlin:** Language for Android mobile application development.

### Frameworks and Libraries

- **Spring Boot:** Backend application framework for building REST APIs and implementing business logic.
- **Spring Security:** Authentication and authorization.
- **Spring Data JPA:** Relational database access and persistence.
- **Spring Modulith:** Support for organizing the backend as a modular monolith.
- **Angular:** Framework for web frontend development.
- **PrimeNG:** UI component library for consistent interface development.
- **Jetpack Compose:** Declarative UI toolkit for Android development.
- **Spring AI:** Potential future integration for AI-powered features and recommendations.

### Data Storage

- **PostgreSQL:** Primary relational database for structured and transactional data, including users, relationships, media metadata, and reviews.
- **MongoDB:** Document-oriented storage for data whose structure benefits from a flexible document model, where justified by specific requirements.
- **MinIO:** Object storage for user-uploaded files and media assets, such as profile pictures and post images.

### Infrastructure and DevOps

- **Docker:** Containerization of application components and supporting services.
- **Docker Compose:** Local orchestration of the application and its dependencies during development.
- **Git and GitHub:** Source control, collaboration, and version management.
- **GitHub Actions:** Continuous integration and deployment automation.
- **OpenAPI:** API documentation and contract specification.

### Architecture and Standards

- **Modular Monolith:** The backend should be organized into cohesive modules with clearly defined responsibilities and boundaries.
- **REST:** Standard communication interface between the web/mobile clients and the backend.
- **WebSocket:** Real-time communication for features such as chat and live notifications, where required.
- **Automated Testing:** JUnit and Mockito for backend unit tests, supplemented by integration tests.
- **API Validation:** Incoming requests should be validated using appropriate backend validation mechanisms.
- **Configuration Management:** Environment-specific configuration and secrets should be managed outside the application source code.

# Functionalities

## Functionality Description

*Detailed description of the main functionalities offered by the system.*

CatMidas 2.0 is a media-oriented social platform designed to help users discover, organize, evaluate, and share works from different media categories, while connecting with other users who share similar interests.

The system will combine media catalog management, social interactions, community features, and personalized recommendations. It will be developed incrementally, starting with the core functionality and gradually evolving into a more complete social platform.

### User Management and Authentication

The system will allow users to create accounts, authenticate themselves, manage their profile information, and configure their account preferences. Authentication and authorization mechanisms will protect restricted resources and ensure that users can only perform actions permitted by their roles and permissions.

### Media Catalog and Personal Library

Users will be able to search for media works, access their details, rate them, and organize them into personal libraries. The system will support recording consumption history and managing favorites. Media metadata may be obtained through external APIs to reduce manual data entry and improve catalog consistency.

### Social Feed and Content Creation

The platform will provide a feed containing relevant posts and activities from followed users and pages. Users will be able to publish content, share opinions about media works, and interact with other publications through likes, comments, and sharing features.

### User Profiles and Social Connections

Each user will have a profile containing public information, activity, and shared media interests, subject to privacy settings. Users will be able to follow other users, explore their activity, and discover new works through their social connections.

### Pages and Communities

The system will support thematic pages focused on specific topics, media categories, franchises, or communities. These pages will provide a shared space for users to follow updates, discuss related works, and discover relevant content.

### Chat and Notifications

Users will be able to exchange private messages through the chat system. Notifications will inform users about relevant events, such as new followers, comments, likes, messages, and activities from followed pages. Real-time communication will be supported where required.

### Media Sharing and Recommendations

Users will be able to recommend works to other users and share media-related content with their social network. The platform will also support personalized recommendations based on available information, including user preferences, ratings, library activity, and interactions.

### AI-Powered Features

Future versions may incorporate AI-based features to improve media discovery and personalization. These features may include contextual recommendations and assistance in discovering works based on user interests. AI functionality will be introduced incrementally and will complement, rather than replace, the platform's core features.

### Administration and Moderation

Authorized administrators will be able to manage reported content, review user reports, and take appropriate moderation actions. These features will help maintain a safe and organized community.

## Workflow

*Diagrams or textual descriptions of the system's main processes (e.g., registration, login, checkout).*

The following workflows describe the expected behavior of the main user journeys. They represent the intended system behavior and can later be converted into flowcharts or sequence diagrams.

### 1. User Registration and Authentication

1. The user accesses the registration page.
2. The user provides the required registration information.
3. The system validates the submitted information and checks for existing accounts.
4. If the information is valid, the system creates the account.
5. The user authenticates using their credentials.
6. The system verifies the credentials and establishes an authenticated session or issues the appropriate authentication tokens.
7. The user gains access to protected features according to their permissions.

**Alternative flows:** Invalid input, an existing account, incorrect credentials, or an unavailable authentication service should result in appropriate error messages.

### 2. Media Search and Library Management

1. The user accesses the media search feature.
2. The user searches by title or other available criteria.
3. The system retrieves matching works from its catalog.
4. If necessary, the system queries an external media metadata provider.
5. The user selects a work and accesses its details.
6. The user adds the work to their personal library, marks it as a favorite, records its consumption status, or submits a rating.
7. The system validates and persists the changes.
8. The updated information becomes available wherever the user's permissions allow it to be displayed.

### 3. Post Creation and Social Interaction

1. The authenticated user opens the post creation interface.
2. The user enters the content and optionally associates a media work or attachment.
3. The system validates the content and checks applicable restrictions.
4. The system stores the post and its associated metadata.
5. The post becomes visible to the intended audience.
6. Other users can view the post and interact with it through supported actions.
7. The system records interactions and generates notifications when applicable.

**Alternative flows:** Invalid content, unauthorized actions, unsupported attachments, or failed persistence should prevent successful publication and provide appropriate feedback.

### 4. Following Users and Feed Generation

1. The user accesses another user's profile.
2. The user selects the follow action.
3. The system validates the action and creates the social relationship.
4. The followed user may receive a notification.
5. The feed incorporates eligible content from followed users and other relevant sources.
6. As new content becomes available, the feed reflects it according to the platform's retrieval and ranking rules.

### 5. Chat and Notifications

1. An authenticated user opens an existing conversation or starts a new one.
2. The system checks whether the user is authorized to access the conversation.
3. The user sends a message.
4. The system validates and stores the message.
5. The recipient receives the message through the available delivery mechanism.
6. The system generates a notification when applicable.
7. The recipient opens the conversation and reads or replies to the message.

**Alternative flows:** Unauthorized access, unavailable recipients, network failures, or message delivery errors should be handled without exposing private conversation data.

### 6. Media Recommendation

1. The user accesses the recommendation feature.
2. The system retrieves available preference data, ratings, library information, and relevant interaction history.
3. The recommendation component identifies potentially relevant works.
4. The system returns an ordered list of recommendations.
5. The user explores the suggested works and may add them to their library or share them with others.
6. The system may use subsequent interactions to improve future recommendations.

The initial implementation may use rule-based or conventional recommendation algorithms. AI-powered approaches can be introduced in later versions.

### 7. Content Reporting and Moderation

1. A user identifies potentially inappropriate content.
2. The user submits a report and selects or describes the reason.
3. The system validates and records the report.
4. An authorized administrator reviews the report.
5. The administrator determines whether action is necessary.
6. The system records the moderation decision and applies the appropriate action.
7. The relevant users are notified when required by the platform's policies.

## Use Cases

*Scenarios describing how users and external actors interact with the system to achieve specific goals.*

### Actors

- **Visitor:** An unauthenticated user who can access publicly available features.
- **Registered User:** An authenticated user who can manage a profile, maintain a media library, and interact with the platform.
- **Administrator:** An authorized user responsible for moderation and administrative operations.
- **External Media Provider:** An external service that supplies metadata about media works.
- **Recommendation Service:** An internal component responsible for generating personalized recommendations.

### UC-01 — Register Account

**Primary Actor:** Visitor

**Preconditions:** The visitor can access the registration interface.

**Main Flow:**

1. The visitor opens the registration page.
2. The visitor provides the required information.
3. The system validates the information.
4. The system creates the account.
5. The system confirms successful registration.

**Postconditions:** A new user account is created.

**Alternative Flows:** The system rejects invalid information or a registration attempt using an already registered identifier.

### UC-02 — Authenticate User

**Primary Actor:** Registered User

**Preconditions:** The user has an existing account.

**Main Flow:**

1. The user submits their credentials.
2. The system validates the credentials.
3. The system establishes an authenticated session or issues authentication tokens.
4. The user accesses authorized features.

**Postconditions:** The user is authenticated.

**Alternative Flows:** Invalid credentials or an unavailable authentication service prevent successful authentication.

### UC-03 — Search for a Media Work

**Primary Actor:** Visitor or Registered User

**Preconditions:** The search feature is available.

**Main Flow:**

1. The actor enters a search query.
2. The system retrieves matching media works.
3. The system displays the results.
4. The actor selects a work to view its details.

**Postconditions:** The selected work's available information is displayed.

**Alternative Flows:** No results are found, or an external metadata provider is unavailable.

### UC-04 — Manage Personal Library

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated.

**Main Flow:**

1. The user selects a media work.
2. The user adds it to their library or updates its status.
3. The system validates the requested operation.
4. The system saves the changes.
5. The system displays the updated library.

**Postconditions:** The user's library reflects the requested changes.

### UC-05 — Publish a Post

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated and permitted to publish content.

**Main Flow:**

1. The user opens the post creation interface.
2. The user provides the post content.
3. The system validates the submission.
4. The system stores the post.
5. The system displays the published content to its intended audience.

**Postconditions:** The post is available according to its visibility settings.

**Alternative Flows:** Invalid content or insufficient permissions prevent publication.

### UC-06 — Interact with a Post

**Primary Actor:** Registered User

**Preconditions:** The user can access the selected post.

**Main Flow:**

1. The user opens a post.
2. The user selects an available action, such as liking, commenting on, or sharing the post.
3. The system validates and records the interaction.
4. The system updates the displayed information.
5. The system generates a notification when applicable.

**Postconditions:** The interaction is recorded and reflected in the interface.

### UC-07 — Follow a User

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated and the target profile is accessible.

**Main Flow:**

1. The user accesses another user's profile.
2. The user selects the follow action.
3. The system validates the relationship.
4. The system records the follow relationship.
5. The interface reflects the updated relationship.

**Postconditions:** The following relationship is established.

**Alternative Flows:** The system rejects invalid relationships, such as following oneself, or prevents the action when access restrictions apply.

### UC-08 — Exchange Private Messages

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated and permitted to access the conversation.

**Main Flow:**

1. The user opens or creates a conversation.
2. The user writes and sends a message.
3. The system validates and stores the message.
4. The system delivers the message to the recipient.
5. The recipient can view and respond to the message.

**Postconditions:** The message is stored and made available to authorized conversation participants.

### UC-09 — Receive Notifications

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated.

**Main Flow:**

1. An event occurs that requires a notification.
2. The system evaluates the notification rules and applicable preferences.
3. The system creates the notification.
4. The notification becomes available to the intended recipient.
5. The recipient views the notification and may navigate to the related content.

**Postconditions:** The notification is recorded and available to the recipient.

### UC-10 — Discover Recommended Media

**Primary Actor:** Registered User

**Supporting Actor:** Recommendation Service

**Preconditions:** The recommendation feature is available.

**Main Flow:**

1. The user accesses the recommendation interface.
2. The system retrieves available user preference and activity data.
3. The recommendation service generates relevant suggestions.
4. The system displays the recommendations.
5. The user explores the suggested works.

**Postconditions:** The user receives a list of recommended media works.

**Alternative Flows:** If insufficient user data is available, the system may provide general recommendations or popular works.

### UC-11 — Create or Manage a Page

**Primary Actor:** Registered User

**Preconditions:** The user is authenticated and authorized to create or manage pages.

**Main Flow:**

1. The user opens the page management interface.
2. The user provides the page information.
3. The system validates the information and permissions.
4. The system creates the page or saves the requested changes.
5. The page becomes available according to its visibility settings.

**Postconditions:** The page is created or updated.

### UC-12 — Report Inappropriate Content

**Primary Actor:** Registered User

**Supporting Actor:** Administrator

**Preconditions:** The user can access the content and the reporting feature is available.

**Main Flow:**

1. The user selects the report action.
2. The user provides the reason for the report.
3. The system records the report.
4. An administrator reviews the report.
5. The administrator decides whether moderation is necessary.
6. The system records and applies the decision.

**Postconditions:** The report is available for review, and any moderation action is recorded.

### UC-13 — Moderate Content

**Primary Actor:** Administrator

**Preconditions:** The administrator is authenticated and has the required permissions.

**Main Flow:**

1. The administrator accesses the moderation interface.
2. The system displays reports and relevant content.
3. The administrator reviews the available information.
4. The administrator approves the content, dismisses the report, or applies an appropriate moderation action.
5. The system records the decision.

**Postconditions:** The moderation outcome is recorded and the relevant content or account is handled accordingly.

# System Architecture

## Architecture Diagram:

Representação visual da arquitetura, como microservices, camadas MVC ou eventos.

```mermaid

flowchart TB
subgraph Clients["Client Applications"]
WEB["Web Application<br/>Angular + TypeScript + PrimeNG"]
MOBILE["Android Application<br/>Kotlin + Jetpack Compose"]
end

subgraph Backend["Backend — Spring Boot Modular Monolith"]
API["REST API<br/>Spring Web + Validation"]
WS["Real-Time API<br/>Spring WebSocket"]
AUTH["Authentication & Authorization<br/>Spring Security"]

subgraph Modules["Application Modules"]
SOCIAL["Social Module<br/>Profiles, Feed, Posts,<br/>Followers, Pages"]
MEDIA["Media Module<br/>Catalog, Search, Library"]
NOTIF["Notification Module<br/>Notifications & Chat Events"]
AI["AI Module<br/>Recommendations"]
end

PERSIST["Persistence Layer<br/>Spring Data JPA / Repositories"]
end

subgraph Data["Data & File Storage"]
DB[("PostgreSQL<br/>Primary Relational Database")]
MONGO[("MongoDB<br/>Optional Document Storage")]
MINIO[("MinIO<br/>User-Uploaded Files")]
end

subgraph External["External Services"]
TMDB["TMDB API"]
BOOKS["Google Books / Open Library"]
GAMES["RAWG API"]
MUSIC["MusicBrainz API"]
AIAPI["AI Provider API<br/>Future Integration"]
end

subgraph Infrastructure["Infrastructure & Quality"]
DOCKER["Docker + Docker Compose"]
CI["GitHub Actions<br/>CI/CD"]
MON["Spring Boot Actuator<br/>Structured Logs"]
TEST["Automated Tests<br/>JUnit + Mockito"]
end

WEB -->|"HTTPS / REST"| API
MOBILE -->|"HTTPS / REST"| API
WEB <-->|"WebSocket"| WS
MOBILE <-->|"WebSocket"| WS

API --> AUTH
WS --> AUTH
API --> SOCIAL
API --> MEDIA
API --> NOTIF
API --> AI

SOCIAL <--> MEDIA
SOCIAL --> NOTIF
MEDIA --> PERSIST
SOCIAL --> PERSIST
NOTIF --> PERSIST
PERSIST --> DB
PERSIST -. "If justified" .-> MONGO

MEDIA --> TMDB
MEDIA --> BOOKS
MEDIA --> GAMES
MEDIA --> MUSIC
MEDIA --> MINIO
AI -. "Future" .-> AIAPI

DOCKER -. "Runs services" .-> Backend
DOCKER -.-> Data
CI -. "Build, test & deploy" .-> Backend
TEST -. "Validates" .-> Backend
MON -. "Health & diagnostics" .-> Backend

classDef future stroke-dasharray: 5 5

```

## Components

*Description of the system's main components, including the frontend, backend, databases, and supporting infrastructure.*

The system is organized into modules with clearly defined responsibilities and boundaries. Modules should communicate through well-defined interfaces, such as public APIs and facades, or through application events when asynchronous communication is appropriate.

The initial implementation will follow a modular monolithic architecture. Spring Modulith will help enforce module boundaries within the backend application. A message broker, such as Apache Kafka or RabbitMQ, may be introduced in the future if the system requires distributed messaging or communication between independent services.

The main components are described below.

### Frontend

#### Web App Module

Responsible for providing the web interface through which users interact with CatMidas. This module will be developed using Angular and TypeScript.

Its responsibilities include:

- Rendering application pages and reusable UI components.
- Managing navigation and user interactions.
- Communicating with the backend through REST APIs.
- Handling authentication state and displaying information according to user permissions.
- Providing interfaces for social interactions, media discovery, profile management, and other platform features.

#### Mobile App Module

Responsible for providing the mobile interface through which users access CatMidas on supported Android devices. This module will be developed using Kotlin and Jetpack Compose.

Its responsibilities include:

- Rendering mobile screens and handling user interactions.
- Communicating with the backend through the same public APIs used by the web application whenever possible.
- Managing authentication and user session state.
- Supporting mobile-oriented interactions and notifications where applicable.

### Backend

The backend will contain the application's business logic, application services, domain rules, and integrations with persistence and external services. Its modules will have explicit responsibilities and should avoid directly accessing another module's internal implementation.

#### Social Web Module

Responsible for the core social networking functionality exposed through the web and mobile applications.

Its responsibilities include:

- Managing user profiles and social relationships.
- Creating and managing posts.
- Handling likes, comments, and other supported interactions.
- Providing feed content.
- Managing pages and community interactions.
- Coordinating social features with other backend modules through their public interfaces or application events.

This module will act as the main application-facing component for social networking features, coordinating the relevant modules when necessary.

#### Media Module

Responsible for managing media works and integrating with external media metadata providers.

Its responsibilities include:

- Searching for media works.
- Retrieving and importing metadata from external APIs.
- Populating the local media catalog with available metadata.
- Managing media information, including supported updates and deletion operations.
- Providing media-related information to other modules through public interfaces.
- Supporting media discovery and the association of works with user libraries, reviews, and recommendations.

The module should handle external provider failures and avoid unnecessary duplication of imported media records.

#### Notification Module

Responsible for managing notifications and coordinating asynchronous application events related to user activity.

Its responsibilities include:

- Processing relevant application events.
- Creating and managing user notifications.
- Notifying users about social interactions, messages, and other relevant activities.
- Supporting notification status management, such as marking notifications as read.
- Providing the foundation for real-time notification delivery where required.

Within the modular monolith, internal application events can initially be handled through Spring's event mechanisms. A dedicated message broker may be introduced if future requirements justify it.

#### Authentication Module

Responsible for authentication, authorization, and identity-related security concerns.

Its responsibilities include:

- Supporting user authentication.
- Integrating with Spring Security.
- Issuing or validating authentication tokens, depending on the selected authentication architecture.
- Enforcing authorization rules and access restrictions.
- Providing security mechanisms for protected API endpoints.
- Supporting account-related security operations where applicable.

Authentication and authorization rules should be enforced by the backend rather than relying exclusively on frontend restrictions.

#### AI Module

Responsible for providing recommendation capabilities and future AI-powered features.

Its responsibilities include:

- Generating media recommendations based on available user preferences and activity.
- Coordinating with the Media Module to retrieve relevant media information.
- Using ratings, library information, and social interactions as recommendation inputs when appropriate.
- Providing a defined interface for other modules to request recommendations.
- Supporting future integration with AI models and external AI services.

The initial recommendation implementation may use conventional algorithms. AI-based recommendations can be introduced incrementally without making them a prerequisite for the platform's core functionality.

#### Storage Module

Responsible for providing persistence-related abstractions and coordinating access to the system's storage infrastructure.

Its responsibilities may include:

- Providing interfaces for data persistence and retrieval where shared abstractions are justified.
- Supporting access to PostgreSQL, MongoDB, and MinIO.
- Centralizing reusable storage-related infrastructure when appropriate.
- Hiding infrastructure-specific implementation details behind suitable interfaces.

The exact boundaries of this module remain an architectural decision to be finalized. Each business module may own its repositories and persistence logic, while shared infrastructure configuration and reusable storage services can be provided separately. This avoids turning the Storage Module into a central dependency for every database operation.

### Databases and Storage

#### PostgreSQL

The primary relational database for structured data and transactional operations, including user information, media metadata, ratings, social relationships, and other entities requiring relational consistency.

#### MongoDB

A document-oriented database that may be used for selected data structures, such as social posts or other documents whose flexible schema provides a clear benefit.

Its use should be based on specific data access and modeling requirements rather than assuming that every social networking feature requires a separate database.

#### MinIO

Object storage for files and binary assets, including profile pictures, post attachments, and other user-uploaded media.

The database should store file metadata and object references where appropriate, while MinIO stores the actual objects.

## Architecture Patterns

*Architectural patterns and communication approaches adopted by the system, such as CQRS, event-driven architecture, microservices, and monolithic architecture.*

### Modular Monolith

The backend will follow a modular monolithic architecture. Business capabilities will be separated into logical modules with explicit responsibilities and controlled dependencies, while initially being deployed as a single backend application.

Spring Modulith will be used to support module organization and help validate architectural boundaries.

### Layered Architecture

Each backend module may organize its implementation into layers, such as API or presentation, application services, domain logic, and infrastructure or persistence.

This separation helps isolate business rules from delivery mechanisms and infrastructure details.

### Event-Driven Communication

Modules may publish and consume application events when an operation needs to notify other parts of the system without creating unnecessary direct dependencies.

Initially, these events may be managed within the application using Spring's event mechanisms. Apache Kafka or RabbitMQ may be considered later if distributed messaging becomes necessary.

### REST API

REST APIs will provide the primary communication interface between the web and mobile applications and the backend.

### Facade Pattern

Public facades may expose a module's supported operations while hiding its internal implementation. Other modules should depend on these public interfaces rather than directly accessing internal classes.

### Repository Pattern

Repositories will encapsulate persistence operations and provide controlled access to stored entities and aggregates.

### Dependency Injection

Spring's dependency injection mechanisms will be used to manage component dependencies and support modularity and testability.

### Future Architectural Extensions

CQRS, distributed microservices, and external message brokers may be considered if future requirements justify their additional complexity. They are not mandatory parts of the initial architecture.

## Folder Structure

*Proposed organization of the source code, applications, shared resources, and infrastructure configuration.*

The repository will organize the frontend applications, backend application, and shared infrastructure resources into separate directories.

The following structure represents the proposed logical organization. Since the initial backend follows a modular monolith, the backend modules will be packages or module boundaries within a single Java Spring Boot project rather than separate Spring Boot applications.

```
CatMidas/
├── frontend/
│   ├── web-app/
│   │   └── <angular-project>/
│   │
│   └── mobile-app/
│       └── <kotlin-android-project>/
│
├── backend/
│   └── <java-spring-boot-project>/
│       └── src/
│           ├── main/
│           │   ├── java/
│           │   │   └── <base-package>/
│           │   │       ├── social/
│           │   │       ├── media/
│           │   │       ├── notification/
│           │   │       ├── authentication/
│           │   │       ├── ai/
│           │   │       └── storage/
│           │   │
│           │   └── resources/
│           │
│           └── test/
│               └── java/
│
├── shared/
│   ├── config/
│   └── scripts/
│
├── infrastructure/
│   ├── docker/
│   ├── docker-compose.yml
│   └── config/
│
├── docs/
│   ├── architecture/
│   ├── api/
│   ├── development/
│   └── decisions/
│
├── .github/
│   └── workflows/
│
├── .gitignore
└── README.md
```

### Folder Responsibilities

- **frontend/web-app:** Contains the Angular web application.
- **frontend/mobile-app:** Contains the Kotlin Android application.
- **backend:** Contains the Java Spring Boot application and its logical business modules.
- **shared:** Contains shared development resources, scripts, or configuration that genuinely need to be reused.
- **infrastructure:** Contains Docker-related files and infrastructure configuration.
- **docs:** Contains project documentation, architectural diagrams, API specifications, and architectural decision records.
- **.github/workflows:** Contains GitHub Actions workflows for testing, building, and deploying the applications.

The folder structure may evolve as the project grows. Module boundaries and responsibilities should remain explicit even if the physical organization changes.

## Integrations

CatMidas will integrate with external APIs, third-party libraries, and supporting services to provide media discovery, authentication, file storage, notifications, and AI-powered features. Integrations should be introduced incrementally, prioritizing reliable, well-documented solutions and minimizing unnecessary dependencies.

### External APIs

- **TMDB API (The Movie Database):** Movie and television metadata, including titles, descriptions, genres, release dates, ratings, and poster images.
- **Google Books API:** Book metadata, including titles, authors, descriptions, ISBNs, and cover images.
- **RAWG Video Games Database API:** Video game metadata, including genres, platforms, release dates, and cover images.
- **MusicBrainz API:** Music metadata, including artists, albums, recordings, and release information.
- **Google Books / Open Library APIs:** Alternative sources for book metadata, depending on data availability and API requirements.
- **AI Provider APIs:** Integration through Spring AI with providers such as OpenAI or Google Gemini for future AI-powered recommendations and content discovery.
- **MinIO S3-Compatible API:** Object storage for user-uploaded images and other media files.
- **WebSocket:** Real-time communication for chat and notifications, implemented through Spring WebSocket.

### Third-Party Libraries and Frameworks

- **Frontend:** Angular, PrimeNG, RxJS, and supporting libraries compatible with the selected Angular version.
- **Backend:** Spring Boot, Spring Security, Spring Data JPA, Spring Modulith, Spring Validation, and other Spring ecosystem components.
- **Mobile:** Kotlin and Jetpack Compose for the Android application.
- **Testing:** JUnit, Mockito, and appropriate frontend testing tools to validate application behavior and integration points.

### Legacy Systems

The project is a refactoring of an existing application. Existing functionality, data structures, and business rules should be evaluated before they are replaced or redesigned. Where legacy data must be preserved, migration scripts and validation procedures should be implemented to ensure data integrity and compatibility with the new architecture.

### Integration Principles

- Encapsulate external services behind dedicated interfaces or adapters to reduce coupling with provider-specific implementations.
- Keep API keys, credentials, and other sensitive configuration outside source control, using environment variables or an appropriate secrets-management solution.
- Apply timeouts, error handling, and retries where appropriate to handle external service failures safely.
- Respect external API rate limits, usage policies, licensing requirements, and attribution requirements.
- Validate and normalize external data before persisting it in the application.
- Use automated tests and mocks to verify integration behavior without depending on live external services for every test.
- Document each integration, including its purpose, configuration, limitations, and fallback behavior.
- Introduce integrations only when they support a defined requirement, avoiding unnecessary dependencies and vendor lock-in.

# Data Modeling

## Domain Model:

```mermaid

erDiagram
    USERS ||--o{ POSTS : creates
    USERS ||--o{ RATINGS : gives
    USERS ||--o{ COMMENTS : writes
    USERS ||--o{ USER_MEDIA_LIBRARY : maintains
    USERS ||--o{ FOLLOWS : follows
    USERS ||--o{ FOLLOWS : is_followed
    USERS ||--o{ NOTIFICATIONS : receives
    USERS ||--o{ GROUP_MEMBERS : joins

    MEDIA_ITEMS ||--o| MOVIES : has
    MEDIA_ITEMS ||--o| SERIES : has
    MEDIA_ITEMS ||--o| SONGS : has
    MEDIA_ITEMS ||--o| BOOKS : has
    MEDIA_ITEMS ||--o| GAMES : has

    MEDIA_ITEMS ||--o{ MEDIA_GENRES : categorized
    GENRES ||--o{ MEDIA_GENRES : classifies
    MEDIA_ITEMS ||--o{ MEDIA_PEOPLE : credits
    PERSONS ||--o{ MEDIA_PEOPLE : participates
    MEDIA_ITEMS ||--o{ MEDIA_AVAILABILITY : available_on
    STREAMING_SERVICES ||--o{ MEDIA_AVAILABILITY : provides

		MEDIA_ITEMS ||--o| SERIES : has
    SERIES ||--o{ EPISODES : contains

    MEDIA_ITEMS ||--o| GAMES : has
    GAMES ||--o{ GAME_PLATFORMS : supports
    PLATFORMS ||--o{ GAME_PLATFORMS : available_on

    MEDIA_ITEMS ||--o{ RATINGS : receives
    MEDIA_ITEMS ||--o{ USER_MEDIA_LIBRARY : saved_in
    MEDIA_ITEMS ||--o{ POST_MEDIA : referenced_in

    POSTS ||--o{ COMMENTS : has
    POSTS ||--o{ REACTIONS : receives
    POSTS ||--o{ POST_MEDIA : contains

    GROUPS ||--o{ GROUP_MEMBERS : has
    GROUPS ||--o{ GROUP_MEDIA : contains
    GROUPS ||--o{ GROUP_PEOPLE : features
    MEDIA_ITEMS ||--o{ GROUP_MEDIA : included_in
    PERSONS ||--o{ GROUP_PEOPLE : associated_with
    
    

    USERS {
        bigint id PK
        varchar username UK
        varchar email UK
        varchar password_hash
        date birthday
        text biography
        varchar avatar_key
        timestamp created_at
        timestamp updated_at
    }

    MEDIA_ITEMS {
        bigint id PK
        varchar title
        varchar media_type
        integer release_year
        text description
        varchar nationality
        timestamp created_at
        timestamp updated_at
    }

    MOVIES {
        bigint media_item_id PK,FK
        integer duration_minutes
    }

    SERIES {
        bigint media_item_id PK,FK
        integer total_seasons
    }
    
    EPISODES {
        bigint id PK
        bigint series_id FK
        integer season_number
        integer episode_number
        varchar title
        text description
        date release_date
        integer duration_minutes
        timestamp created_at
        timestamp updated_at
    }

    SONGS {
        bigint media_item_id PK,FK
        integer duration_seconds
    }

    BOOKS {
        bigint media_item_id PK,FK
        integer page_count
        varchar isbn
    }

    GAMES {
        bigint media_item_id PK,FK
        varchar developer
        varchar publisher
    }
 
    PLATFORMS {
        bigint id PK
        varchar name UK
        varchar manufacturer
        varchar platform_type
        integer release_year
    }

    GAME_PLATFORMS {
        bigint game_id PK,FK
        bigint platform_id PK,FK
        date release_date
    }

    PERSONS {
        bigint id PK
        varchar name
        varchar nationality
        date birth_date
    }

    GENRES {
        bigint id PK
        varchar name UK
    }

    MEDIA_PEOPLE {
        bigint media_item_id PK,FK
        bigint person_id PK,FK
        varchar role PK
    }

    STREAMING_SERVICES {
        bigint id PK
        varchar name
        varchar url
    }

    MEDIA_AVAILABILITY {
        bigint media_item_id PK,FK
        bigint streaming_service_id PK,FK
        varchar url
    }

    RATINGS {
        bigint id PK
        bigint user_id FK
        bigint media_item_id FK
        numeric score
        timestamp created_at
    }

    COMMENTS {
        bigint id PK
        bigint user_id FK
        bigint post_id FK
        text content
        timestamp created_at
    }

    POSTS {
        bigint id PK
        bigint user_id FK
        text content
        timestamp created_at
        timestamp updated_at
    }
    

```

## Database Schema:

Estrutura de tabelas, índices, relacionamentos.

### Core Tables

#### MediaItems

Stores common information shared by all media types.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Media identifier | PK |
| Title | VARCHAR(255) | Media title | Not null |
| MediaType | VARCHAR(30) | Movie, Series, Song, Book, or Game | Not null |
| ReleaseYear | INTEGER | Original release year |  |
| Description | TEXT | Media description |  |
| Nationality | VARCHAR(100) | Country of origin |  |
| CoverImageKey | VARCHAR(500) | Object storage reference | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### Movies

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Reference to media item | PK, FK |
| DurationMinutes | INTEGER | Movie duration | Not null |

#### Series

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Reference to media item | PK, FK |
| TotalSeasons | INTEGER | Number of seasons | Nullable |
| TotalEpisodes | INTEGER | Number of episodes  | Nullable |

#### Episodes

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemid | BIGINT | Reference to media item | PK, FK |
| EpisodeNumber | INTEGER | Episode number | Nullable |
| EpisodeName | VARCHAR(255) | Episode name | Nullable |
| EpisodeSeason | INTEGER | Episode season number | Nullable |

#### Songs

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Reference to media item | PK, FK |
| DurationSeconds | INTEGER | Song duration in seconds | Not null |
| Studio | VARCHAR(255) | Recording studio | Nullable |
| Producer | VARCHAR(255) | Music producer | Nullable |

#### Books

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Reference to media item | PK, FK |
| PageCount | INTEGER | Number of pages | Nullable |
| ISBN | VARCHAR(20) | International Standard Book Number | Unique, nullable |

#### Games

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Reference to media item | PK, FK |
| Developer | VARCHAR(255) | Game developer | Nullable |
| Publisher | VARCHAR(255) | Game publisher | Nullable |

#### Episodes

Stores individual episodes belonging to a series season.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Episode identifier | PK |
| SeriesId | BIGINT | Parent series identifier | FK, not null |
| SeasonNumber | INTEGER | Season number | Not null |
| EpisodeNumber | INTEGER | Episode number within the season | Not null |
| Title | VARCHAR(255) | Episode title | Not null |
| Description | TEXT | Episode description | Nullable |
| ReleaseDate | DATE | Original release date | Nullable |
| DurationMinutes | INTEGER | Episode duration in minutes | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

**Constraints:**

- Unique constraint on `(SeriesId, SeasonNumber, EpisodeNumber)`.
- `SeasonNumber` and `EpisodeNumber` must be greater than zero.
- `DurationMinutes` must be greater than zero when provided.
- Deleting a series should delete its associated episodes, using `ON DELETE CASCADE`.

#### Platforms

Stores gaming platforms supported by games.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Platform identifier | PK |
| Name | VARCHAR(100) | Platform name | Unique, not null |
| Manufacturer | VARCHAR(100) | Platform manufacturer | Nullable |
| PlatformType | VARCHAR(50) | Console, PC, Handheld, Mobile, etc. | Not null |
| ReleaseYear | INTEGER | Platform release year | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### GamePlatforms

Junction table connecting games with their supported platforms.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| GameId | BIGINT | Game identifier | PK, FK |
| PlatformId | BIGINT | Platform identifier | PK, FK |
| ReleaseDate | DATE | Game release date on the platform | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |

**Constraints:**

- Composite primary key on `(GameId, PlatformId)`.
- Both foreign keys must reference existing records.
- Deleting a game or platform should remove the corresponding relationship records.

#### Persons

Stores individuals associated with media production.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Person identifier | PK |
| Name | VARCHAR(255) | Person's name | Not null |
| Nationality | VARCHAR(100) | Person's nationality | Nullable |
| BirthDate | DATE | Date of birth | Nullable |
| Biography | TEXT | Person biography | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### Genres

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Genre identifier | PK |
| Name | VARCHAR(100) | Genre name | Unique, not null |

#### StreamingServices

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Streaming service identifier | PK |
| Name | VARCHAR(255) | Streaming service name | Not null |
| Url | VARCHAR(500) | Official service URL | Not null |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

### Relationship Tables

#### MediaPeople

Connects media items with their associated people, including their roles.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Media item identifier | PK, FK |
| PersonId | BIGINT | Person identifier | PK, FK |
| Role | VARCHAR(50) | Director, Actor, Author, Artist, Producer, etc. | PK |

#### MediaGenres

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Media item identifier | PK, FK |
| GenreId | BIGINT | Genre identifier | PK, FK |

#### MediaAvailability

Connects media items with streaming services or other distribution platforms.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| MediaItemId | BIGINT | Media item identifier | PK, FK |
| StreamingServiceId | BIGINT | Streaming service identifier | PK, FK |
| Url | VARCHAR(500) | Direct link to the media, when available | Nullable |

### Social Tables

#### Users

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | User identifier | PK |
| Username | VARCHAR(50) | Public username | Unique, not null |
| Email | VARCHAR(255) | User email | Unique, not null |
| PasswordHash | VARCHAR(255) | Securely hashed password | Not null |
| Birthday | DATE | User's birth date | Nullable |
| Biography | TEXT | User profile description | Nullable |
| AvatarKey | VARCHAR(500) | Avatar object storage reference | Nullable |
| CreatedAt | TIMESTAMP | Account creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### Posts

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Post identifier | PK |
| UserId | BIGINT | Author identifier | FK, not null |
| Content | TEXT | Post content | Not null |
| CreatedAt | TIMESTAMP | Publication date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### PostMedia

Connects posts with media items referenced or shared in their content.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| PostId | BIGINT | Post identifier | PK, FK |
| MediaItemId | BIGINT | Referenced media identifier | PK, FK |

#### Comments

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Comment identifier | PK |
| PostId | BIGINT | Related post | FK, not null |
| UserId | BIGINT | Comment author | FK, not null |
| Content | TEXT | Comment content | Not null |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### Reactions

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Reaction identifier | PK |
| PostId | BIGINT | Related post | FK, not null |
| UserId | BIGINT | User who reacted | FK, not null |
| Type | VARCHAR(30) | Like or other reaction type | Not null |
| CreatedAt | TIMESTAMP | Reaction date | Not null |

Unique constraint: `(PostId, UserId)`.

#### Ratings

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Rating identifier | PK |
| UserId | BIGINT | Rating author | FK, not null |
| MediaItemId | BIGINT | Rated media item | FK, not null |
| Score | NUMERIC(3,1) | Rating score | Not null |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

Unique constraint: `(UserId, MediaItemId)`.

#### UserMediaLibrary

Stores the relationship between users and the media items in their personal libraries.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| UserId | BIGINT | User identifier | PK, FK |
| MediaItemId | BIGINT | Media item identifier | PK, FK |
| Status | VARCHAR(30) | Planned, In Progress, Completed, Dropped, etc. | Not null |
| PersonalRating | NUMERIC(3,1) | User's personal rating | Nullable |
| Notes | TEXT | Personal notes | Nullable |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### Follows

Represents the social relationship between users.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| FollowerId | BIGINT | User who follows | PK, FK |
| FollowedId | BIGINT | User being followed | PK, FK |
| CreatedAt | TIMESTAMP | Follow date | Not null |

A user cannot follow themselves. Unique constraint: `(FollowerId, FollowedId)`.

#### Groups

Represents communities or thematic collections.

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Group identifier | PK |
| Name | VARCHAR(255) | Group name | Not null |
| Kind | VARCHAR(50) | Group category | Not null |
| Description | TEXT | Group description | Nullable |
| CreatedBy | BIGINT | Group creator | FK, not null |
| CreatedAt | TIMESTAMP | Creation date | Not null |
| UpdatedAt | TIMESTAMP | Last update date | Not null |

#### GroupMembers

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| GroupId | BIGINT | Group identifier | PK, FK |
| UserId | BIGINT | Member identifier | PK, FK |
| Role | VARCHAR(30) | Owner, Admin, or Member | Not null |
| JoinedAt | TIMESTAMP | Membership date | Not null |

#### GroupMedia

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| GroupId | BIGINT | Group identifier | PK, FK |
| MediaItemId | BIGINT | Media item identifier | PK, FK |

#### GroupPeople

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| GroupId | BIGINT | Group identifier | PK, FK |
| PersonId | BIGINT | Person identifier | PK, FK |

#### Notifications

| Field Name | Data Type | Description | Constraint |
| --- | --- | --- | --- |
| Id | BIGINT | Notification identifier | PK |
| UserId | BIGINT | Recipient identifier | FK, not null |
| Type | VARCHAR(50) | Notification type | Not null |
| ReferenceId | BIGINT | Related entity identifier | Nullable |
| IsRead | BOOLEAN | Read status | Not null, default false |
| CreatedAt | TIMESTAMP | Creation date | Not null |

### Relationships

The original `Ecosystem` table is replaced by the central `MediaItems` entity. This avoids a table containing multiple nullable foreign keys, one for each media type.

| Relationship | Type | Description |
| --- | --- | --- |
| MediaItems – Movies | 1:1 | A media item can have movie-specific information. |
| MediaItems – Series | 1:1 | A media item can have series-specific information. |
| MediaItems – Songs | 1:1 | A media item can have song-specific information. |
| MediaItems – Books | 1:1 | A media item can have book-specific information. |
| MediaItems – Games | 1:1 | A media item can have game-specific information. |
| MediaItems – Persons | N:N | A media item can involve multiple people, and a person can participate in multiple works. |
| MediaItems – Genres | N:N | A media item can have multiple genres. |
| MediaItems – StreamingServices | N:N | A media item can be available on multiple services. |
| Users – Posts | 1:N | A user can publish multiple posts. |
| Users – MediaItems | N:N | Users can maintain personal media libraries. |
| Users – Users | N:N | Users can follow other users. |
| Users – Ratings | 1:N | A user can rate multiple media items. |
| MediaItems – Ratings | 1:N | A media item can receive multiple ratings. |
| Posts – Comments | 1:N | A post can have multiple comments. |
| Posts – Reactions | 1:N | A post can receive multiple reactions. |
| Groups – Users | N:N | Users can participate in multiple groups. |
| Groups – MediaItems | N:N | Groups can contain multiple media items. |
| Groups – Persons | N:N | Groups can feature multiple people. |
| Series — Episodes | 1:N | A series can contain multiple episodes. Each episode belongs to one series. |
| Games — Platforms | N:N | A game can be available on multiple platforms, and a platform can support multiple games. |

### Indexes and Constraints

The following indexes and constraints should be considered to improve query performance and preserve data integrity:

- Primary keys on all entities.
- Foreign key constraints on all relationships.
- Unique indexes on `Users.Username`, `Users.Email`, `Genres.Name`, and `Books.ISBN`.
- Composite unique constraints on `Ratings(UserId, MediaItemId)`, `Follows(FollowerId, FollowedId)`, and `Reactions(PostId, UserId)`.
- Indexes on `MediaItems.Title`, `MediaItems.MediaType`, and `MediaItems.ReleaseYear`.
- Indexes on `Posts(UserId, CreatedAt)` and `Comments(PostId, CreatedAt)`.
- Indexes on `Follows(FollowerId)` and `Follows(FollowedId)`.
- Indexes on `Notifications(UserId, IsRead, CreatedAt)`.
- Indexes on junction table foreign keys to support relationship queries.
- Index `Episodes(SeriesId, SeasonNumber, EpisodeNumber)` to support episode lookup and ordering.
- Add a unique index on `Platforms.Name`.
- Index `GamePlatforms(PlatformId)` to efficiently retrieve games available on a platform.
- Use a composite primary key on `GamePlatforms(GameId, PlatformId)` to prevent duplicate associations.

Use database migrations to version and manage schema changes throughout development.

# Development Planning

## Cronogram:

Marcos principais e entregas (ex.: Sprints ou fases do ciclo de vida).

## Development Strategy:

Agile, Scrum, Kanban ou Waterfall.

## Tasks Division:

Backlog do produto e atribuição de tarefas.

## Management Tools:

Ex.: Jira, Trello, Asana.

# Tools and Techs

## Frontend

*Frameworks, UI component libraries, and tools used to build the web and mobile interfaces.*

### Web Application

- **Angular:** Main framework for developing the web application.
- **TypeScript:** Primary programming language for the Angular frontend.
- **PrimeNG:** UI component library providing reusable components for tables, forms, dialogs, menus, notifications, and other interface elements.
- **Angular Router:** Client-side navigation and route management.
- **RxJS:** Reactive programming for asynchronous operations and data streams.
- **SCSS:** Styling and customization of the application's visual components.

### Mobile Application

- **Kotlin:** Primary programming language for Android development.
- **Jetpack Compose:** Declarative UI toolkit for building the Android interface.

## Backend

*Programming languages, frameworks, and libraries used to implement business logic and expose application services.*

- **Java 21+:** Primary programming language for backend development.
- **Spring Boot:** Framework for building the backend application and REST APIs.
- **Spring Modulith:** Support for organizing and validating module boundaries within the modular monolith.
- **Spring Security:** Authentication, authorization, and API security.
- **Spring Data JPA:** Persistence and database access for relational data.
- **Spring Validation:** Request and data validation.
- **Spring Web:** Implementation of REST endpoints and HTTP communication.
- **Spring WebSocket:** Real-time communication for features such as chat and live notifications, where required.
- **Spring AI:** Potential future integration for AI-powered recommendations and other intelligent features.
- **Maven:** Dependency management and build automation.
- **JUnit and Mockito:** Unit testing and automated verification of backend business logic.

## Database

*Relational and non-relational databases, as well as object storage technologies used to persist application data.*

- **PostgreSQL:** Primary relational database for structured data, including users, media metadata, ratings, social relationships, and other transactional information.
- **MongoDB:** Document-oriented database for selected data structures, such as social posts, where a flexible document model provides a clear advantage.
- **MinIO:** S3-compatible object storage for user-uploaded files and media assets, including profile pictures and post attachments.

## DevOps

*Tools used for containerization, version control, continuous integration, and deployment automation.*

- **Docker:** Containerization of the backend, frontend deployment components, and supporting services.
- **Docker Compose:** Local orchestration of the application and its dependencies during development.
- **Git:** Distributed version control.
- **GitHub:** Source code hosting, repository management, and collaboration.
- **GitHub Actions:** Automation of build, test, and deployment workflows.
- **Nginx:** Potential reverse proxy for routing requests to the appropriate application components in a deployed environment.

## Monitoring

*Tools and practices used for application logging, system monitoring, error diagnosis, and performance analysis.*

### Initial Monitoring Strategy

- **Structured Application Logging:** Consistent log formats to support troubleshooting and investigation of application errors.
- **Spring Boot Actuator:** Application health checks and operational information for the Spring Boot backend.
- **Docker Logs:** Access to container output during development and deployment.

### Future Monitoring and Observability

- **Prometheus:** Potential collection and storage of application and infrastructure metrics.
- **Grafana:** Potential dashboards for visualizing metrics and monitoring system behavior.
- **Centralized Logging:** A dedicated logging solution may be introduced if the volume and operational complexity of application logs justify it.

Monitoring tools will be introduced incrementally according to the project's operational needs. The initial implementation will prioritize health checks, useful logs, and the ability to diagnose failures before adopting a more comprehensive observability stack.

# Quick Start

## Installing:

Instruções para configurar rapidamente o ambiente.

## Config Steps:

Demonstração básica de como usar ou integrar o software.

Arquivos de configuração, variáveis de ambiente e parâmetros.

## Requirements:

Ferramentas necessárias antes da instalação.

# Software Use

## User Interface (UI/UX):

Explicação da interface, menus, e botões.

## Functionalities:

Descrição detalhada de cada recurso.

## Use examples:

Cenários práticos com instruções passo a passo.

## Commands and APIs

Lista e exemplos de comandos ou endpoints.

# API

## General Description:

O propósito da API e como acessá-la.

## Endpoints:

Lista com métodos (GET, POST, etc.), parâmetros e respostas.

## Authentication:

Como autenticar usando tokens, chaves, etc.

## Error and Status Code:

Significado dos status HTTP ou códigos de erro personalizados.

## Examples:

Chamadas práticas usando cURL, Postman ou código.

# Tests

## Tests Methods:

Estratégia geral (testes unitários, integração, etc.).

Ferramentas e comandos necessários.

## Tests Coverage:

Quais funcionalidades foram testadas.

## Reports:

Como interpretar resultados de testes.

# Deploy

## Environments:

Explicação de ambientes de desenvolvimento, staging e produção.

## Deploy Process:

Passo a passo para realizar o deploy.

## Automations:

Ferramentas CI/CD usadas (Jenkins, GitHub Actions, etc.).

## Rollback:

Procedimentos para reverter um deploy problemático.

# Security

## Security Practices:

Como proteger o software e os dados.

## Access Management:

Controle de usuários e permissões.

## Cryptography:

Detalhes de proteção de dados em trânsito e em repouso.

## Logs and Auditory**:**

Monitoramento de atividades no sistema.

# Error Handling and Messages