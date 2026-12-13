# IndicTrust
### A Lightweight Reliability Assessment Framework for Small Language Models Across Indian Languages

IndicTrust is an experimental research prototype that explores lightweight, post-generation reliability assessment for Small Language Models (SLMs), with an initial focus on English, Hindi, Tamil, and Telugu.

The framework combines multilingual semantic similarity, Unicode script consistency, and generation-completeness indicators to categorize generated responses into answer, review, and abstention candidates.

**Project status:** Experimental prototype — independent human validation is pending.

---

## Problem Statement

Small Language Models can generate responses that appear fluent but may contain incomplete, inconsistent, or semantically questionable information.

This challenge becomes more complex in multilingual settings, particularly for languages with different scripts and varying levels of representation in multilingual models.

IndicTrust explores whether lightweight post-generation signals can help identify responses that may require further review, without fine-tuning the underlying language model.

## Objectives

- Explore response-level reliability assessment across multiple languages.
- Measure semantic similarity between generated responses and reference answers.
- Analyze Unicode script consistency.
- Examine generation-completeness indicators.
- Compare rule-based response decision policies.
- Explore answer, review, and abstention-based response handling.

## Supported Languages

| Language | Code |
|---|---|
| English | en |
| Hindi | hi |
| Tamil | ta |
| Telugu | te |

## Technology Stack

- **Programming:** Python
- **Deep Learning:** PyTorch
- **Language Model:** Qwen2.5-1.5B-Instruct
- **Embeddings:** Multilingual Sentence Transformers
- **Semantic Assessment:** Cosine similarity
- **Text Processing:** Unicode script analysis
- **Environment:** Google Colab
- **Data Analysis:** Pandas, NumPy

## Framework Architecture

```text
User Question
     |
     v
Small Language Model
     |
     v
Generated Response
     |
     v
Post-Generation Assessment
     |
     +-------------------------+
     |                         |
     v                         v
Semantic Similarity      Script Consistency
     |                         |
     +------------+------------+
                  |
                  v
       Generation Completeness
                  |
                  v
          Decision Engine
                  |
       +----------+----------+
       |          |          |
       v          v          v
     Answer     Review    Abstention
    Candidate  Candidate   Candidate
```

## Assessment Components

### 1. Semantic Similarity

Compares generated responses with reference answers using multilingual sentence embeddings.

The similarity score is an exploratory signal and does not independently establish factual correctness.

### 2. Script Consistency

Uses Unicode character ranges to estimate the proportion of characters belonging to the expected writing system.

This measures script consistency, not language fluency or translation quality.

### 3. Generation Completeness

Examines available generation information and output characteristics to identify potentially incomplete responses.

Exact generation metadata is not available for every baseline response in the current experiments.

### 4. Decision Engine

Uses rule-based policies to categorize responses into:

- `ANSWER_CANDIDATE`
- `CLARIFICATION_OR_REVIEW`
- `ABSTAIN_CANDIDATE`

The policies are exploratory and have not yet been independently calibrated against human judgments.

## Experimental Dataset

The current experimental dataset contains:

- 80 question-response records.
- 20 question intents.
- 4 languages.
- 4 broad domains: technology, education, science, and general knowledge.

The dataset and reference translations are provisional and require independent linguistic review.

## Experimental Findings

The current experiments compare two rule-based decision policies.

| Decision | Policy V1 | Policy V2 |
|---|---:|---:|
| Answer candidate | 9 | 32 |
| Clarification / review | 68 | 45 |
| Abstention candidate | 3 | 3 |

Policy V2 changes the decision distribution by assigning more responses to the answer-candidate category.

This comparison demonstrates a change in policy behavior, not an established improvement in factual accuracy or reliability.

## Project Structure

```text
IndicTrust/
├── README.md
├── IndicTrust_Research.ipynb
├── dataset/
├── notebooks/
├── src/
├── experiments/
├── results/
└── research/
    └── references.bib
```

The repository structure will be expanded as implementation modules, datasets, and reproducibility documentation are organized.

## Limitations

- The current dataset is relatively small.
- Translation quality and reference answers require human review.
- Semantic similarity does not guarantee factual correctness.
- Script consistency does not measure linguistic fluency.
- Exact generation metadata is incomplete for the baseline dataset.
- Decision thresholds are exploratory rather than independently calibrated.
- Independent human evaluation is still pending.
- Results should not be interpreted as proof of hallucination prevention.

## Future Work

- Conduct independent human evaluation across all four languages.
- Review and improve multilingual reference translations.
- Calibrate decision thresholds using human judgments.
- Evaluate precision, recall, and other appropriate metrics after obtaining reliable labels.
- Expand the dataset and include additional Indic languages.
- Improve generation-completeness monitoring.
- Conduct broader comparative experiments.

## Research References

See [`research/references.bib`](research/references.bib) for the working bibliography.

## Current Status

IndicTrust is an ongoing experimental research project. The current release documents the prototype, initial experiments, and exploratory policy comparison. Further validation is required before making claims about its effectiveness.

---

*IndicTrust explores lightweight and transparent approaches to multilingual response assessment, with a focus on responsible handling of uncertain model outputs.*
