import { useState } from "react";
// import axios from "axios";
import Sidebar from "./components/Sidebar";
import DashboardPanel from "./components/DashboardPanel";
import API from "./API/api";


function App() {
  const [activeSection, setActiveSection] = useState("");
  const [companies, setCompanies] = useState([]);
  const [selectedCompany, setSelectedCompany] = useState("");
  const [companiesLoaded, setCompaniesLoaded] = useState(false);
  const [loadingCompanies, setLoadingCompanies] = useState(false);
  const [viewerToken, setViewerToken] = useState("");

  const handleCompanyClick = async (company) => {
  setSelectedCompany(company);

  try {
   const res = await API.get("/api/databricks/viewer-token", {
      params: { symbol: company },
    });

    const data = await res.data;

    const token1 = data.token;
    console.log("Token:", token1);

    setViewerToken(token1);
  } catch (error) {
    console.error("Error fetching viewer token:", error);
  }
};

  async function handleCompaniesClick() {
    setActiveSection("companies");

    if (companiesLoaded) return;

    try {
      setLoadingCompanies(true);
      const res = await API.get("/api/companies");
      setCompanies(res.data);
      setCompaniesLoaded(true);
    } catch (error) {
      console.error("Error fetching companies:", error);
    } finally {
      setLoadingCompanies(false);
    }
  }

  return (
    <div style={styles.app}>
      <Sidebar
        activeSection={activeSection}
        handleCompaniesClick={handleCompaniesClick}
        companies={companies}
        selectedCompany={selectedCompany}
        handleCompanyClick={handleCompanyClick}
        loadingCompanies={loadingCompanies}
      />

      <div style={styles.main}>
        <DashboardPanel selectedCompany={selectedCompany} viewerToken={viewerToken} />
      </div>
    </div>
  );
}

const styles = {
  app: {
    display: "flex",
    minHeight: "100vh",
    fontFamily: "Arial, sans-serif",
    backgroundColor: "#f8fafc",
  },
  main: {
    flex: 1,
    padding: "30px",
  },
};

export default App;
