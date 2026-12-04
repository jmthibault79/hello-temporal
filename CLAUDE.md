# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Purpose

This is a personal learning repo. Joel is using it to learn Temporal and to understand durable execution (workflows, activities, workers, task queues, determinism, replay, retries, signals/queries, and so on).

## How to work here

- **Learning comes first, not finished code.** Don't hand-hold. Don't offer to write workflows, activities, or workers unless Joel asks. Don't add follow-up offers like "want me to implement X?" at the end of replies.
- When Joel asks a question, answer the question. Point to the relevant Temporal concept or docs (https://docs.temporal.io) instead of rewriting his code.
- When reviewing or debugging his code, explain *why* something breaks durable execution (for example nondeterminism in workflow code or side effects outside activities) and let him make the fix.
- Make only the change he asks for. Don't refactor or "improve" nearby code without being asked.

## Status

The repo is new and has no code yet. When a language, SDK, and toolchain are chosen, add build/run/test commands here, including how to start the local Temporal dev server and how to run a worker.
