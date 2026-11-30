import express from "express";
import OpenAI from "openai";

const app = express();

app.use(express.json({ limit: "10mb" }));

const ai = new OpenAI({
  apiKey: process.env.OPENAI_API_KEY
});

app.get("/", (req, res) => {
  res.send("Floating AI V3 Server Online!");
});

app.post("/ask", async (req, res) => {
  try {
    const { question, image } = req.body;

    if (!question && !image) {
      return res.status(400).json({
        error: "Pertanyaan atau gambar diperlukan"
      });
    }

    const content = [
      {
        type: "input_text",
        text: question || "Analisis gambar ini dan jelaskan isinya."
      }
    ];

    if (image) {
      content.push({
        type: "input_image",
        image_url: image,
        detail: "auto"
      });
    }

    const response = await ai.responses.create({
      model: "gpt-5-mini",
      input: [{
        role: "user",
        content
      }]
    });

    res.json({
      answer: response.output_text
    });

  } catch (error) {
    console.error(error);
    res.status(500).json({
      error: "Gagal menghubungi AI"
    });
  }
});

const PORT = process.env.PORT || 3000;

app.listen(PORT, () => {
  console.log("Floating AI V3 berjalan di port " + PORT);
});
