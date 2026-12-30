# Assignment 11 — Student Profile and Registration Page

## Project Overview
A responsive student profile and registration page created as a single project using HTML5, CSS3 and Bootstrap 5.

## Technologies Used
- HTML5 — semantic page structure and accessible form elements
- CSS3 — box model, typography, custom styling and media queries
- Bootstrap 5.3 — responsive navbar, grid system, form controls and buttons
- Flexbox — navigation and flexible skill list
- CSS Grid — student avatar alignment

## Project Structure
```text
Assignment11_StudentProfile/
├── index.html
├── css/
│   └── style.css
└── README.md
```

## Features
1. Semantic structure using `header`, `nav`, `main`, `section`, `article` and `footer`.
2. Student profile with academic details, skills and career objective.
3. Registration form with labels and suitable input types:
   - text, email, telephone, date, select, radio, textarea and checkbox.
4. CSS box model using `box-sizing: border-box`, padding, borders and margins.
5. Responsive Bootstrap grid layout and custom CSS media queries.
6. Responsive navigation menu using Bootstrap's navbar component.

## How to Run
1. Extract the project ZIP file.
2. Open the `Assignment11_StudentProfile` folder.
3. Open `index.html` in Chrome, Edge or Firefox.
4. An internet connection is needed to load Bootstrap from the CDN.

## Responsive Testing
Use browser developer tools (`F12` → Toggle device toolbar) and test these viewport widths:

| Device | Viewport width | Expected layout |
|---|---:|---|
| Mobile | 375px | Single-column profile and form; collapsed navigation |
| Tablet | 768px | Responsive grid; form fields may appear in two columns |
| Desktop | 1366px | Two-column profile layout and full navigation |

Check that there is no horizontal scrolling, the form labels remain readable, and the navigation toggler works on mobile.

## Notes
- The profile information is sample content. Replace it with your own details before submission.
- The form demonstrates front-end validation. It does not save data because no backend or database is connected.
