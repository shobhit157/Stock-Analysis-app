function Sidebar({
  activeSection,
  handleCompaniesClick,
  companies,
  selectedCompany,
  handleCompanyClick,
  loadingCompanies,
}) {
  return (
    <div style={styles.sidebar}>
      <h2 style={styles.logo}>Stock Dashboard</h2>

      <div
        style={{
          ...styles.menuItem,
          backgroundColor: activeSection === "companies" ? "#dbeafe" : "#f8fafc",
        }}
        onClick={handleCompaniesClick}
      >
        Companies
      </div>

      {activeSection === "companies" && (
        <div style={styles.subList}>
          {loadingCompanies ? (
            <p style={styles.loadingText}>Loading companies...</p>
          ) : (
            companies.map((company, index) => (
              <div
                key={index}
                style={{
                  ...styles.subItem,
                  backgroundColor:
                    selectedCompany === company ? "#93c5fd" : "transparent",
                }}
                onClick={() => handleCompanyClick(company)}
              >
                {company}
              </div>
            ))
          )}
        </div>
      )}
    </div>
  );
}

const styles = {
  sidebar: {
    width: "260px",
    backgroundColor: "#0f172a",
    color: "white",
    padding: "20px",
    boxSizing: "border-box",
    minHeight: "100vh",
  },
  logo: {
    marginBottom: "30px",
    fontSize: "24px",
    fontWeight: "bold",
  },
  menuItem: {
    padding: "12px 16px",
    borderRadius: "8px",
    cursor: "pointer",
    color: "#0f172a",
    fontWeight: "bold",
    marginBottom: "12px",
  },
  subList: {
    marginTop: "10px",
    paddingLeft: "8px",
  },
  subItem: {
    padding: "10px 12px",
    borderRadius: "6px",
    cursor: "pointer",
    marginBottom: "8px",
    color: "white",
    fontSize: "14px",
  },
  loadingText: {
    color: "#cbd5e1",
    fontSize: "14px",
    marginTop: "8px",
  },
};

export default Sidebar;
