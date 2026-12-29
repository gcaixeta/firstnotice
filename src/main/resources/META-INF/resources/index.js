let currentStep = 0;
const claimApi = "/api/claim";

const prevButton = document.querySelector("#previous-button");
const nextButton = document.querySelector("#next-button");
const submitButton = document.querySelector("#submit-button");

const claimForm = document.querySelector("#claim-form");
const formStatus = document.querySelector("#form-status");

const steps = Array.from(document.querySelectorAll(".form-step"));

async function handleSubmit(event) {
  event.preventDefault();

  // Pressing Enter submits the form from any step: treat it as "Next".
  if (currentStep < steps.length - 1) {
    nextStep();
    return;
  }

  if (!isStepValid(steps[currentStep])) return;

  formStatus.textContent = "";

  const data = Object.fromEntries(new FormData(claimForm));

  try {
    const res = await fetch(claimApi, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data),
    });

    if (!res.ok) throw new Error(`Claim API returned ${res.status}`);

    const claim = await res.json();
    console.log("Claim opened successfully:", claim);

    claimForm.reset();
    showStep(0);
    formStatus.textContent = "Claim submitted successfully.";
  } catch (err) {
    console.error("Error calling claim api:", err);
    formStatus.textContent = "Could not submit the claim. Please try again.";
  }
}

claimForm.addEventListener("submit", handleSubmit);

function showStep(index) {
  currentStep = index;
  const lastIndex = index === steps.length - 1;
  steps.forEach((step, i) => step.classList.toggle("hidden", i !== index));
  prevButton.classList.toggle("hidden", index === 0);
  nextButton.classList.toggle("hidden", lastIndex);
  submitButton.classList.toggle("hidden", !lastIndex);
}

function isStepValid(step) {
  const fields = [...step.querySelectorAll("input, textarea, select")];
  return fields.every((field) => field.reportValidity());
}

function prevStep() {
  showStep(currentStep - 1);
}

function nextStep() {
  if (isStepValid(steps[currentStep])) showStep(currentStep + 1);
}

showStep(0);
