jest.mock("axios", () => ({
  create: () => ({ interceptors: { request: { use: jest.fn() }, response: { use: jest.fn() } } }),
}));

import { getErrorMessage } from "./api/api";

test("returns an API error message when one is available", () => {
  const error = { response: { data: { message: "Incorrect email or password." } } };
  expect(getErrorMessage(error)).toBe("Incorrect email or password.");
});

test("returns a useful fallback for network errors", () => {
  expect(getErrorMessage({})).toBe("Unable to connect to WeekPulse.");
});
