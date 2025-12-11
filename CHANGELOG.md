# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## [Unreleased]

## [2025.12.10]

### Added
- PhantomQueue2.java native java implementation (for testing representation)
- test/componennts/PhantomQueue1LTest.java test fixture
- test/components/PhantomQueueTest.java test fixture
- Implementation for hashCode() in PhantomQueueSecondary.java
- Use case demos in /examples

### Changed
- PhantomQueue1L.java to include transferFrom
- equals() in PhantomQueueSecondary.java to use hashCode() method
- getQueue() in PhantomQueueSecondary.java to include TTL for better comparison

## [2025.11.21]

### Added
- Branch for kernel-implementation
- transferFrom and newInstance to kernel interface
- PhantomQueue1L kernel implementation
- junit and hamcrest jar to /lib

### Changed
- PhantomQueueSecondary to include empty transferFrom implementation
- PhantomQueueKernel to include interface for transferFrom and newInstance
- CHANGELOG.md progress tracking order

### Removed
- javadoc for overridden methods as instructed

## [2025.11.07]

### Added
- Branch for abstract-class
- Abstract class implementation PhantomQueueSecondary.java
- newInstance(), front(), frontTTL(), and transferFrom() methods to kernel interface

### Changed
- Kernel interface to include several methods for the sole purpose of preserving TTL for each element

## [2025.10.30]

### Added
- Readded interfaces & hierarchy diagram
- Added getQueue to the abstract interface

### Updated
- Convention and Correspondence according to OSU guidelines

## [2025.10.23]

### Added
- Created interfaces for PhantomQueue component

### Updated
- Changed design to include getQueue, which returns the values in queue as a string

## [2025.10.09]

### Added
- Designed a proof of concept for PhantomQueue component

## [2024.12.30]

- Added table-based rubrics to all 6 parts of the project
- Updated gitignore to exclude more files
- Fixed image markdown in the interfaces document

## [2024.08.07]

### Added

- Added `/bin` to `.gitignore`, so binaries are no longer committed
- Added the TODO tree extensions to `extensions.json`
- Added the `todo-tree.general.showActivityBarBadge` setting to `settings.json`
- Added the `todo-tree.tree.showCountsInTree` setting to `settings.json`
- Added the VSCode PDF extension to `extensions.json`
- Added `java.debug.settings.vmArgs` setting to enable assertions (i.e., `-ea`)
- Added information about making branches to all parts of the project
- Added information about how to update the CHANGELOG to every part of the
  project
- Added information about how to make a pull request to every part of the
  project
  - Added components to 01 homework

### Changed

- Updated `settings.json` to format document on save using `editor.formatOnSave`
  setting
- Updated `settings.json` to exclude certain files from markdown to PDF
  generation using `markdown-pdf.convertOnSaveExclude` setting
- Updated `settings.json` to use latest `java.cleanup.actions` setting
- Updated `settings.json` to automatically choose line endings using `files.eol`
  setting
- Updated `settings.json` to organize imports automatically on save using the
  `editor.codeActionsOnSave` and `source.organizeImports` settings
- Changed the component brainstorming assignment to ask a few clarifying
  questions
- Changed the component brainstorming example from `Point3D` to `NaturalNumber`
  to avoid the getter/setter trend
- Updated assignment feedback sections to include a link to a survey that
  I'll actually review
- Updated README to include step about using template repo
- Updated part 3 rubric to include a hierarchy diagram
- Updated part 6 rubric to account for overall polish

### Fixed

- Fixed issue where checkstyle paths would not work on MacOS

### Removed

- Removed `java.saveActions.organizeImports` setting from `settings.json`
- Removed references to `Point3D` completely

## [2024.01.07]

### Added

- Added a list of extensions to capture the ideal student experience
- Added PDFs to the `.gitignore`
- Added the OSU checkstyle config file
- Added the OSU formatter config file
- Added a `settings.json` file to customize the student experience
- Created a README at the root to explain how to use the template repo
- Created initial drafts of the six portfolio assessments
- Added READMEs to key folders like `test` and `lib` to explain their purpose


[unreleased]: https://github.com/jrg94/portfolio-project/compare/v2024.08.07...HEAD
[2024.08.07]: https://github.com/jrg94/portfolio-project/compare/v2024.01.07...v2024.08.07
[2024.01.07]: https://github.com/jrg94/portfolio-project/releases/tag/v2024.01.07
