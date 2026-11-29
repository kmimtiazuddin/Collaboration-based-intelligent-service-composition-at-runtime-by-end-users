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
├── src/        # Prototype source code
├── tests/      # Tests and evaluation scenarios
└── README.md
```

> The prototype source code will be added soon.

## License

To be decided.
