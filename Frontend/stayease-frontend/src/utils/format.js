export const types = ["SINGLE", "DOUBLE", "DELUXE", "SUITE"];
export const money = (n) =>
  new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR",
    maximumFractionDigits: 2,
  }).format(n);
export const date = (offset = 0) => {
  let d = new Date();
  d.setDate(d.getDate() + offset);
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, "0")}-${String(d.getDate()).padStart(2, "0")}`;
};
export const nights = (a, b) =>
  Math.round((Date.parse(b) - Date.parse(a)) / 86400000);
