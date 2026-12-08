import React from "react";
import { render, screen, fireEvent } from "@testing-library/react";
import SearchBar from "./SearchBar";

test("Suche übergibt den eingegebenen Titel", () => {
  const onSearch = jest.fn();

  render(<SearchBar onSearch={onSearch} onReset={jest.fn()} />);

  fireEvent.change(screen.getByPlaceholderText("Search games..."), {
    target: { value: "Minecraft" },
  });

  fireEvent.click(screen.getByRole("button", { name: "Search" }));

  expect(onSearch).toHaveBeenCalledWith("Minecraft");
});
