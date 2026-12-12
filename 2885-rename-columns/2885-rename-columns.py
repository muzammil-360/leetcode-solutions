import pandas as pd

def renameColumns(students: pd.DataFrame) -> pd.DataFrame:
    students.rename(columns={"id":"student_id"},inplace="true")
    students.rename(columns={"first":"first_name"},inplace="true")
    students.rename(columns={"last":"last_name"},inplace="true")
    students.rename(columns={"age":"age_in_years"},inplace="true")
    return students