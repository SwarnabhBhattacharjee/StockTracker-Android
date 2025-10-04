# Stock Tracker Android App

A comprehensive Android application for tracking equity stock transactions with profit/loss reporting, customizable categories, and multi-account support.

## Features

### Core Functionality
- **Transaction Management**: Add, edit, and view stock transactions (buy/sell)
- **Multi-Account Support**: Manage multiple brokerage accounts
- **Portfolio Tracking**: View current holdings and unrealized P&L
- **P&L Reporting**: Detailed profit and loss reports with filtering options
- **Customizable Categories**: Add tax and charge categories with custom rates

### Data Management
- **JSON Export/Import**: Export all data to JSON format for backup and portability
- **Google Drive Sync**: Automatic backup and sync with Google Drive
- **Local Storage**: SQLite database with Room for offline access

### User Interface
- **Material Design**: Modern UI with Material 3 components
- **Bottom Navigation**: Easy access to main sections
- **Interactive Charts**: Visual representation of P&L data
- **Responsive Design**: Optimized for different screen sizes

## Technology Stack

- **Language**: Kotlin
- **Architecture**: MVVM with Repository pattern
- **Database**: Room (SQLite)
- **UI**: Material Design 3, View Binding, Navigation Component
- **Async**: Kotlin Coroutines, LiveData
- **Charts**: MPAndroidChart
- **Sync**: Google Drive API
- **JSON**: Gson

## Project Structure

```
app/src/main/java/com/stocktracker/app/
├── data/
│   ├── dao/                 # Data Access Objects
│   ├── database/            # Room database setup
│   ├── entity/              # Database entities
│   └── model/               # Data models for business logic
├── repository/              # Repository pattern implementation
├── service/                 # Services for export/import and sync
├── ui/                      # UI components (Activities/Fragments)
│   ├── transactions/        # Transaction management UI
│   ├── portfolio/           # Portfolio view UI
│   ├── reports/             # P&L reports UI
│   └── settings/            # Settings and configuration UI
└── StockTrackerApplication.kt
```

## Database Schema

### Entities
- **Stock**: Stock information (symbol, name, sector, exchange)
- **BrokerageAccount**: Brokerage account details
- **Category**: Tax and charge categories
- **Transaction**: Stock transactions with foreign keys
- **TransactionCharge**: Link between transactions and charges/taxes

### Key Relationships
- Transactions link to Stocks and BrokerageAccounts
- TransactionCharges link Transactions to Categories
- All relationships use foreign keys with cascade delete

## Features Implementation

### 1. Transaction Management
- Add/edit transactions with stock selection
- Support for buy/sell transaction types
- Link transactions to brokerage accounts
- Add custom charges and taxes per transaction

### 2. Portfolio Tracking
- Calculate current holdings from transaction history
- Show average purchase price and current values
- Display unrealized P&L (when current prices available)

### 3. P&L Reporting
- Realized P&L calculations from completed transactions
- Filter by date range, stock, or brokerage account
- Export reports to different formats

### 4. Customization
- Add/manage brokerage accounts
- Create custom tax categories (e.g., STCG, LTCG)
- Create custom charge categories (e.g., brokerage, STT)
- Set default rates for percentage-based charges

### 5. Data Export/Import
- Export all data to JSON format
- Import data from JSON files
- Maintain data integrity with proper validation

### 6. Google Drive Sync
- Automatic backup of all transaction data
- Restore data from Google Drive backup
- Secure authentication with Google Sign-In

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API level 24 or higher
- Google Play Services for Drive API

### Setup
1. Clone the repository
2. Open project in Android Studio
3. Sync project with Gradle files
4. Set up Google Drive API credentials in Google Cloud Console
5. Add your `google-services.json` file to the app directory
6. Build and run the application

### Google Drive Setup
1. Create a project in Google Cloud Console
2. Enable Google Drive API
3. Create credentials for Android application
4. Add SHA-1 certificate fingerprints
5. Download and add `google-services.json`

## Usage

### Adding Transactions
1. Navigate to Transactions tab
2. Tap the floating action button (+)
3. Fill in transaction details:
   - Stock symbol and name
   - Transaction type (Buy/Sell)
   - Quantity and price
   - Select brokerage account
   - Add applicable charges and taxes
4. Save transaction

### Managing Accounts
1. Go to Settings
2. Select "Brokerage Accounts"
3. Add new accounts with broker details
4. Enable/disable accounts as needed

### Creating Categories
1. Go to Settings
2. Select "Categories"
3. Add tax or charge categories
4. Set default rates for automatic calculation

### Viewing Reports
1. Navigate to Reports tab
2. Select date range and filters
3. View P&L breakdown by stocks/accounts
4. Export data if needed

### Data Backup
1. Sign in to Google account
2. Use "Sync with Google Drive" in Settings
3. Data automatically backs up to Drive
4. Restore by downloading from Drive

## Data Models

### Transaction Flow
1. **Stock Entry**: Add stock details or select existing
2. **Account Selection**: Choose brokerage account
3. **Transaction Details**: Enter buy/sell information
4. **Charges/Taxes**: Apply relevant categories
5. **Calculation**: Automatic total amount calculation
6. **Storage**: Save to local database
7. **Sync**: Optional backup to Google Drive

### P&L Calculations
- **Realized P&L**: (Sell Amount - Buy Amount) for sold stocks
- **Unrealized P&L**: (Current Value - Investment) for held stocks
- **Average Price**: Total investment / Total quantity for holdings

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new features
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Future Enhancements

- Real-time stock price integration
- Advanced charting and analytics
- Tax calculation and reporting
- Portfolio rebalancing suggestions
- Dividend tracking
- Multi-currency support
- Dark theme support
- Bulk import from CSV files

## Support

For support and questions, please open an issue in the GitHub repository.