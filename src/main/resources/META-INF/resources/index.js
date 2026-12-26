let actualStep = 1;

const form1 = document.querySelector("#form1");
const form2 = document.querySelector("#form2");
const form3 = document.querySelector("#form3");
const form4 = document.querySelector("#form4");

const prevButton = document.querySelector("#previous-button");
const nextButton = document.querySelector("#next-button");
const submitButton = document.querySelector("#submit-button");

const forms = [];
forms.push(form1);
forms.push(form2);
forms.push(form3);
forms.push(form4);

console.log(`Actual step: ${actualStep}`);

function hide(element) {
  element.classList.add("hidden");
}

function show(element) {
  element.classList.remove("hidden");
}

function changeActiveFormStep(active) {
  console.log(`Now rendering step ${active}`);
}

function prevStep() {
  console.log("[START] - Processing prev step. Actual step:", actualStep);
  actualStep--;

  forms[actualStep - 1].classList.remove("hidden");
  forms[actualStep].classList.add("hidden");

  if (actualStep === 3) {
    hide(submitButton);
    show(nextButton);
  } else if (actualStep === 1) {
    hide(prevButton);
  }

  console.log("[END] - Processing prev step. Actual step:", actualStep);
}

function nextStep() {
  console.log("[START] - Processing next step. Actual step:", actualStep);
  actualStep++;

  forms[actualStep - 2].classList.add("hidden");
  forms[actualStep - 1].classList.remove("hidden");

  if (actualStep === forms.length) {
    hide(nextButton);
    show(submitButton);
  } else if (actualStep === 2) {
    show(prevButton);
  }
  console.log("[END] - Processing next step. Actual step:", actualStep);
}

function submitNewClaim() {}
