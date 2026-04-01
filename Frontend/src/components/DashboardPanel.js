import React, { useEffect } from "react";
import { DatabricksDashboard } from "@databricks/aibi-client";

function DashboardPanel({ selectedCompany, viewerToken }) {
  useEffect(() => {
    if (!selectedCompany || !viewerToken) return;

    console.log("selectedCompany:", selectedCompany);
    console.log("viewerToken:", viewerToken);

    const container = document.getElementById("dashboard-container");
    if (!container) return;

    container.innerHTML = "";

    const dashboard = new DatabricksDashboard({
      instanceUrl: "https://dbc-70919ccb-7a88.cloud.databricks.com",
      workspaceId: "7474657217696285",
      dashboardId: "01f12ced525211ccb09ea734c41f566e",
      token: viewerToken,
      container: container,
    });

    dashboard.initialize();
  }, [selectedCompany, viewerToken]);


  return (
    <div style={styles.wrapper}>
      <h1 style={styles.heading}>Analytics Dashboard</h1>

      <div style={styles.card}>
        {!selectedCompany ? (
          <p>Select a company from the left sidebar.</p>
        ) : (
          <>
            <h2>{selectedCompany}</h2>
           <div id="dashboard-container" style={{ width: "100%", height: "800px" }}></div>
          </>
        )}
      </div>
    </div>
  );
}

const styles = {
  wrapper: {
    width: "100%",
  },
  heading: {
    marginBottom: "20px",
  },
  card: {
    backgroundColor: "white",
    borderRadius: "12px",
    padding: "20px",
    boxShadow: "0 2px 8px rgba(0,0,0,0.08)",
    minHeight: "500px",
  },
};

export default DashboardPanel;