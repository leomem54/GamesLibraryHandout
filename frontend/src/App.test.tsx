import React from "react";
import { render, screen } from "@testing-library/react";
import App from "./App";

test("zeigt die Games Library Überschrift", () => {
  render(<App />);
  expect(screen.getByText("Games Library")).toBeInTheDocument();
});
