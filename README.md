# Android Project 6 - BitFit Part 2

Submitted by: **Adaeze Ufomadu**

**BitFit** is a health metrics app that allows users to track how many hours they sleep and how many cups of water they drink each day. The app now has two screens that you switch between with a bottom navigation bar. The Entries screen shows every saved entry and has a button to add a new one. The Dashboard screen shows a summary of the entered data, including totals, averages, the latest entry, and a trend.

Time spent: **26** hours spent in total

## Required Features

The following **required** functionality is completed:

- [x] **Use at least 2 Fragments**
- [x] **Create a new dashboard fragment where users can see a summary of their entered data**
- [x] **Use one of the Navigation UI Views (BottomNavigation, Drawer Layout, Top Bar) to move between the fragments**

The following **optional** features are implemented:

- [ ] **Add a more advanced UI (e.g: Graphing) for tracking trends in metrics**
- [ ] **Implement daily notifications to prompt users to fill in their data**

The following **additional** features are implemented:

- [x] All required features from BitFit Part 1 still work (create entry screen, entries saved in a Room database, list updates from the database, entries are kept after restarting the app)
- [x] Separate landscape layout for the Entries screen
- [x] Input check that shows a message if a field is empty or not a number

## Video Walkthrough

Here's a walkthrough of implemented user stories:

<img src='walkthrough.gif' title='Video Walkthrough' width='' alt='Video Walkthrough' />

GIF created with ScreenToGif

## Notes

The main change was moving the list out of the activity and into its own fragment, then adding a dashboard fragment that reads from the same database. Both fragments get their data from Room, so the dashboard updates on its own when a new entry is saved. I used a navigation graph with a bottom navigation bar, and the menu item ids had to match the fragment ids in the graph for the tabs to work.

## License

    Copyright 2026 Adaeze Ufomadu

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
