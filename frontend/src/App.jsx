import { useState } from "react";
import "./App.css";

const API_URL = "http://localhost:8080";

function App() {
  const [file, setFile] = useState(null);
  const [keyword, setKeyword] = useState("");
  const [results, setResults] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  const uploadFile = async () => {
    if (!file) {
      setMessage("Please select a PDF file first.");
      return;
    }

    const formData = new FormData();
    formData.append("file", file);

    setLoading(true);
    setMessage("");

    try {
      const response = await fetch(
        `${API_URL}/documents/upload`,
        {
          method: "POST",
          body: formData,
        }
      );

      const data = await response.text();

      if (!response.ok) {
        throw new Error(data);
      }

      setMessage("✅ " + data);
    } catch (error) {
      console.error(error);
      setMessage("❌ Unable to connect to backend.");
    } finally {
      setLoading(false);
    }
  };

  const searchDocuments = async () => {
    if (!keyword.trim()) {
      setMessage("Please enter a keyword.");
      return;
    }

    setLoading(true);
    setMessage("");

    try {
      const response = await fetch(
        `${API_URL}/documents/search?keyword=${encodeURIComponent(
          keyword
        )}`
      );

      if (!response.ok) {
        throw new Error("Search failed");
      }

      const data = await response.json();

      setResults(data);

      if (data.length === 0) {
        setMessage("No matching documents found.");
      }
    } catch (error) {
      console.error(error);
      setMessage("❌ Unable to connect to backend.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">

      <div className="container">

        <h1>🔎 AI Document Search</h1>

        <p className="subtitle">
          Upload your documents and search their content instantly.
        </p>

        {/* Upload Section */}
        <div className="card">

          <h2>📄 Upload Document</h2>

          <input
            type="file"
            accept=".pdf"
            onChange={(e) => setFile(e.target.files[0])}
          />

          {file && (
            <p className="selected-file">
              Selected: {file.name}
            </p>
          )}

          <button
            onClick={uploadFile}
            disabled={loading}
          >
            {loading ? "Uploading..." : "Upload PDF"}
          </button>

        </div>

        {/* Search Section */}
        <div className="card">

          <h2>🔍 Search Documents</h2>

          <div className="search-box">

            <input
              type="text"
              placeholder="Enter keyword e.g. Java, React, MySQL"
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
              onKeyDown={(e) => {
                if (e.key === "Enter") {
                  searchDocuments();
                }
              }}
            />

            <button
              onClick={searchDocuments}
              disabled={loading}
            >
              Search
            </button>

          </div>

        </div>

        {/* Message */}
        {message && (
          <div className="message">
            {message}
          </div>
        )}

        {/* Results */}
        <div className="results">

          <h2>📚 Search Results</h2>

          {results.length === 0 && !message.includes("No matching") ? (
            <p className="empty">
              Search for a keyword to find matching documents.
            </p>
          ) : null}

          {results.map((document) => (
            <div className="result-card" key={document.id}>

              <div className="result-header">

                <h3>
                  📄 {document.fileName}
                </h3>

                <span>
                  {document.fileType}
                </span>

              </div>

              <p>
                {document.extractedText}
              </p>

            </div>
          ))}

        </div>

      </div>

    </div>
  );
}

export default App;