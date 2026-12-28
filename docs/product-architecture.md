# MLT Global Quest — Product Architecture

**Status:** Foundation specification  
**Product direction:** International Medical Laboratory Science learning and professional-development ecosystem.

## Product principles

- Build for academic depth, scientific accuracy, practical understanding, and long-term maintainability.
- Do not impose a fixed total subject count. The curriculum is extensible as disciplines and science evolve.
- A learner may open any available subject or topic at any time. No compulsory sequence, attendance, daily target, or monthly syllabus deadline.
- The 12-month period describes subscription validity only; it is not a prescribed learning journey.
- Keep the learner interface focused. Do not add slogans, filler copy, decorative controls, or features without a clear user benefit.
- Clearly distinguish implemented, reviewed, planned, and unavailable capabilities.

## Product divisions

1. **MLT University** — foundational through advanced academic learning.
2. **Advanced Virtual Medical Lab** — microscopy, interactive models, instrument concepts, and safe educational simulations.
3. **Global Career Academy** — professional competencies, career pathways, communication, and specialization guidance.
4. **AI Intelligence Center** — grounded tutoring, search, practice, feedback, and learning assistance.

Research, innovation, professional standards, and the knowledge atlas are cross-platform capabilities, not isolated marketing sections.

## Academic branch taxonomy

The initial top-level taxonomy contains these ten branches. Branches may grow; this is not a subject-count limit.

1. Basic Medical Sciences
2. Hematology & Coagulation Sciences
3. Clinical Chemistry Sciences
4. Microbiological Sciences
5. Histopathology & Cellular Sciences
6. Transfusion & Immunohematology
7. Molecular & Advanced Diagnostics
8. Specialized Diagnostic Sciences
9. Laboratory Technology & Management
10. Research, Clinical & Emerging Sciences

Each branch contains subjects, specializations, topics, subtopics, and learning resources. Every topic must belong to its correct subject and branch. Cross-disciplinary relationships should be represented as links, not duplicate or misplaced navigation entries.

## Learning resource model

A subject may contain, where appropriate:

- Structured explanations from fundamentals to advanced concepts.
- Learning objectives and prerequisite knowledge.
- Scientific principles, morphology, diagrams, and interactive visualizations.
- Educational practical workflows, methods, limitations, and quality considerations.
- Case-based reasoning and clinical correlations.
- MCQs with explanations, verified previous-year questions where rights and provenance are clear, viva, and assessments.
- References with edition, version, or access date.
- Revision resources and learner notes.

A resource type is included when it improves understanding; not every topic needs every media type.

## Navigation and discovery

- One canonical home/discovery entry.
- Dedicated subject navigation showing only that subject's topics.
- Hierarchical navigation: branch → subject → topic → subtopic → learning resource.
- Global search, filters, breadcrumbs, direct links, and previous/next navigation where useful.
- Responsive navigation for mobile and desktop.
- Minimize navigation friction without sacrificing readable lesson layout.
- Verify internal links, anchors, subject routing, cross-module links, and JavaScript-driven navigation before release.

## AI and simulation principles

- AI responses should be grounded in reviewed platform content and authoritative references where available.
- Show uncertainty and source context; do not fabricate references or claim clinical diagnostic authority.
- Use AI for tutoring, explanation, question generation, feedback, revision, and content discovery.
- Use 3D/WebGL and simulation only where they provide a real learning benefit and remain usable on supported devices.
- Simulations are educational and do not replace supervised, authorized laboratory practice or institutional SOPs.

## Subscription and update model

- Proposed membership validity: 12 months.
- During an active membership, learners may access eligible available content without a compulsory study sequence.
- Renewal is optional and may include a returning-learner discount under clearly disclosed terms.
- New eligible content and product improvements may be released over time.
- AI usage, live support, cloud services, and other cost-sensitive services must have transparent limits and terms.
- Retention/export of notes, progress, and earned records must be defined before commercial launch.

## Academic quality and governance

- Map curriculum against relevant university syllabi, professional competencies, and emerging disciplines.
- Maintain topic-level coverage and review status.
- Record sources, versions, reviewers, and review dates.
- Review medical/scientific content against current authoritative textbooks, professional standards, manufacturer instructions, and applicable local requirements.
- Do not present one procedure as universal when methods or institutional SOPs differ.
- Respect copyright and licensing for images, slides, question banks, standards, and other learning materials.
- Certificates must have transparent criteria and must not imply accreditation or professional licensing that the platform does not possess.

## Product quality gates

A module is not complete until:
- Its content is present and editorially reviewed.
- Its learning resources and references are checked.
- Its navigation and links work.
- Mobile and desktop layouts are tested.
- Accessibility, performance, and basic security checks are completed.
- Implemented status is accurately recorded.

## Architecture decisions still open

Choose production technologies only after requirements are defined for identity, accounts, privacy, learner progress, content authoring, search, AI services, media delivery, analytics, payments, entitlements, backups, and support operations. Preserve the existing working project while introducing changes incrementally on a development branch.
