package com.example.simplesampleapp.domain

class RepositoryCoordinator {
    // The data we are fetching doesn't get updated often. We could build a local db cache
    // manager for results we already got instead of constantly refetching the full list.  Abstracting out a coordinator
    // in the domain layer would manage data. This will also allow a better "offline first" user experience, and
    // would reduce hosting and maintenance costs especially at scale.
}