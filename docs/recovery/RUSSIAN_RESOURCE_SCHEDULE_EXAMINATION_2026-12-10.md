# Russian Resource Schedule — Source Examination

**Record:** RU-RESOURCE-SCHEDULE-EXAMINATION-001  
**Date examined:** 2026-12-10  
**Source filename:** `Свод.ведом.матер.и_оборуд._от_16.08(2).pdf`  
**SHA-256:** `c8c810bbeb609728594580cbe9f9779ef5eedab38d1ac384b84ec081a8c459a1`  
**File size:** 1,709,538 bytes  
**Status:** SOURCE-INSPECTED / DOCUMENT IDENTIFIED / PROJECT RELATIONSHIP UNRESOLVED  
**Authority effect:** NONE

## 1. Document identity

This file is a 136-page Russian-language construction resource and equipment schedule, not an academic scientific paper.

- Visible title: **Сводная ведомость материальных ресурсов и оборудования** — “Consolidated statement of material resources and equipment”.
- Secondary visible label: **Ведомость ресурсов на стройку** — “Resource schedule for construction”.
- PDF metadata title: **Сводная ресурсная ведомость**.
- Software identified on the pages: **АВС (edition 2024.7)**.
- PDF metadata identifies Microsoft Excel 2016 as creator/producer.
- PDF metadata creation date: 2024-08-16 15:57:10 +05:00; modification date: 2024-08-16 18:09:46 +05:00.
- Pricing basis printed in the document: current prices of 2024.
- Currency: Kazakhstani tenge (KZT).

The project description on page 1 is construction of a school for 300 students in Shayan village, Shayan rural district, Baidibek district, Turkestan region, excluding external engineering networks.

The “construction name” and local-estimate basis fields are blank in the extracted page text. The final page contains signature lines for the project chief engineer and estimate-department head, but the supplied copy shows no completed signatures. The file therefore does not, by itself, establish approval, contract execution, procurement, delivery, payment or completed construction.

## 2. Numbered resource sections

The document has two separately numbered schedules:

| Section | Numbering | Count |
|---|---:|---:|
| Material resources | 1–1,521 | 1,521 |
| Contractor-supplied equipment | 1–928 | 928 |
| Total numbered entries | Two separate sequences | 2,449 |

The section boundary appears after material item 1,521 on page 83 and before contractor-supplied equipment item 1 on page 84.

The material section includes structural steel, concrete, windows, doors, insulation, waterproofing, finishes, lighting, electrical and fire-protection materials.

The equipment section includes infrastructure and educational equipment. Examples directly visible on pages 84–85 include:
- transformer substation and gas boiler plant;
- Ethernet access switches and a server;
- laptops and desktop computers;
- robotics kits for artificial intelligence fundamentals, computer vision and autonomous-vehicle programming in Python;
- FIRST Tech Challenge and FIRST Lego League robotics sets;
- biology kits, interactive panels and laboratory workbenches.

The final page includes lower-cost educational and demonstration items such as a communicating-vessels set and demonstration thermometer.

## 3. Financial summary as printed

| Category | Printed amount |
|---|---:|
| Material resources | ₸1,355,569,799 |
| Contractor-supplied equipment | ₸506,486,559 |
| Total schedule | ₸1,862,056,357.44 |

The displayed whole-tenge subtotals add to ₸1,862,056,358, which is ₸0.56 above the displayed overall total. Because the subtotals are printed without decimal places while the grand total retains kopeks, this may reflect rounding of the displayed subtotals. The source alone does not establish an accounting error; the underlying unrounded calculation/export would be needed to reconcile it.

The material list also contains zero-valued entries and a final negative adjustment line: item 1,521 lists spring steel wire with quantity -0.5011 kg and total -₸710.56. Preserve this as a source-recorded negative line; do not silently convert it into a positive procurement quantity.

## 4. Relevance to the Alchemic Fusion Reactor

The schedule has a possible **resource-planning and cost-estimation** use for the Alchemic Fusion Reactor. It provides an example of a structured bill-of-materials / equipment schedule with:

- resource code and source classification;
- item description;
- unit of measure;
- quantity;
- unit price;
- extended amount;
- separate material and contractor-equipment categories;
- dated pricing basis and project scope.

This can inform a future Reactor output for engineering schemes: a versioned bill of materials, equipment list, quantity/unit model, cost basis, procurement assumptions, and resource constraints. The robotics, computing, server and laboratory-equipment entries may also serve as examples when modeling a research or invention-lab equipment plan.

**This is a reusable document-structure pattern, not scientific evidence.** The school schedule has no established connection to A.U.R.A.K.A.I., ReGenesis, the Alchemic Fusion Reactor, or a particular invention. Do not import its prices, quantities, suppliers, or equipment as current estimates for another project.

## 5. Data-quality and provenance cautions

Before using this schedule as a computational fixture:

1. Preserve the original PDF and SHA-256.
2. Preserve the Russian source descriptions and any later translations as separate fields.
3. Keep the two numbering sequences in separate namespaces.
4. Preserve source codes, units, quantities, decimal precision and negative/zero entries exactly.
5. Record the 2024 price basis; do not present it as current pricing.
6. Keep displayed subtotals separate from the overall total and retain the ₸0.56 presentation-precision difference.
7. Do not infer procurement status, payment, delivery, construction completion or approval from a resource schedule.

## 6. Disposition

- Document type: construction resource/equipment schedule.
- Language: Russian.
- Page count: 136.
- Numbered entries: 1,521 material resources + 928 contractor-supplied equipment.
- Financial basis: 2024 KZT prices.
- Potential Reactor use: BOM/resource/cost-planning schema example.
- Scientific findings: none established by this document.
- Relationship to A.U.R.A.K.A.I.: UNRESOLVED / NO CONNECTION ESTABLISHED.
- Authority effect: NONE.
