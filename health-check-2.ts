import { Router } from "express";

// Health check route: GET /health -> 200 "ok".
export const healthCheck = Router();

healthCheck.get("/health", (_req, res) => {
  res.status(200).send("ok");
});
