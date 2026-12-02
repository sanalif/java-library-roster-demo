# Java library roster demo

An incomplete object-oriented programming exercise using in-memory book and member lists.

## Origin and attribution

Original assignment: PostTest-PBO-W7 (Java OOP coursework). The existing README is the Microsoft VS Code Java starter guide. The source tree uses src/library/main and src/library/model; VS Code Java dependency-management documentation: https://github.com/microsoft/vscode-java-dependency#manage-dependencies.

## Scope and verification

This draft is based on static inspection of the collected default-branch snapshot only, not repository history. Runtime was not tested. No installation, repository code execution, or remote changes were performed.

## Implemented in source

- LibrarySystem contains methods to add and display books and members.
- The main method constructs a fixed example dataset.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

- Book.java and Member.java are empty, although LibrarySystem imports and instantiates these classes. Source compilation is expected to be blocked until both models are implemented.
- A checked-in class file is a generated artifact, not evidence that the current source builds.
- No persistence, lending workflow, or interactive menu is implemented.

## Suggested next work (not implemented or promised)

Implement the missing models, rebuild from source in an ignored output directory, and add behavior tests.

## Source map

- `README.md`
- `src/library/main/LibrarySystem.java`
- `src/library/model/Book.java`
- `src/library/model/Member.java`
## Repository identity

Current repository: `sanalif/java-library-roster-demo`. Original repository identifier: `PostTest-PBO-W7`. The original coursework context and contribution history are retained.
