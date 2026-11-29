# Collaboration-based Intelligent Service Composition at Runtime by End Users

A mechanism that lets end users with no programming knowledge define their own rules and conditions, from which an optimal composition of collaborative services is generated automatically and adapted to the user's context at runtime.

## Motivation

Mobile users rely on services for travel, communication, search and business, but many of these services:

- are only available at certain times,
- lack robustness,
- do not take the user's mobility into account,
- cannot be controlled or configured by the end user.

Neither extreme works well. **Unguided automation** may pick a service that doesn't suit this user in this context. **Explicitly naming service instances** leaves the user to optimize at runtime, in an environment where services come and go.

## Core research question

How can end users with no programming knowledge define their own rules or conditions so that an optimal service composition is generated automatically and adapts to their context and the moment, without falling back on unguided automation or on choosing every service instance by hand?

## Objectives

Develop a mechanism for end-user service composition that covers:

1. **End-user involvement:** concepts for involving end users in service composition.
2. **Runtime service selection:** choosing the best service from the available alternatives, based on the user's preferences, the available services and the current context.
3. **Adaptation and re-composition:** automatically adjusting the composition as the user's needs change, including re-composition at runtime.

## Contribution

*Intelligent service composition*: unlike current dynamic composition mechanisms, end users can define the conditions that decide which service instance is selected at runtime.

## Evaluation

The solution is validated with a scenario-based evaluation using a proof-of-concept prototype.

## Repository structure

```
.
├── docs/       # Thesis, papers, diagrams
├── src/        # Prototype source code (Appendix B of the thesis)
├── tests/      # Tests and evaluation scenarios
└── README.md
```

### Source files (`src/`)

| Listing | File | Purpose |
|---|---|---|
| B.1 | `FileWatcher.java` | Abstract `TimerTask` that detects changes to a monitored file |
| B.2 | `FlowControl.java` | Entry point: watches the `.ecore` model and triggers the parser on every change |
| B.3 | `Parser.java` | Parses the UbiCompForAll `.ecore` model and generates MUSIC middleware code |
| B.4 | `EvaluatorDetail.java` | Data holder for property-evaluator details |
| B.5 | `Component.java` | Data holder for a parsed component |
| B.6 | `Attribute.java` | Data holder for a component attribute |
| B.7 | `SendEmailService.java` | Example service: simulated e-mail sender |
| B.8 | `SendSMSService.java` | Example service: simulated SMS sender |

The files are transcribed from Appendix B of the thesis (KTH, 2011). Line numbering matches the printed listings.

### Build

```
javac -d out src/*.java
java -cp out FlowControl
```

### Notes

- `FlowControl.java` originally instantiated `ParserTest`, which is not included in the thesis appendix; it now uses `new Parser()`.
- `FlowControl.java` uses a hard-coded Windows path to `example.ecore`. Change it to your local model file.
- The generated code targets the [MUSIC](http://www.ist-music.eu) middleware, which is needed to compile and run the generated output.

## License

To be decided.
