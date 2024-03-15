import argparse
import time
import re

parser = argparse.ArgumentParser(description='manual to this script')
parser.add_argument('--file', type=str, default=None)

args = parser.parse_args()

print("transform file: {}".format(args.file))

table = None
comments = []
indexs = []
output = ''

fi = open(args.file, 'r')

lines = fi.readlines()
for line in lines:

    if line.startswith('USE'):
        continue

    if line.startswith('/*'):
        continue

    if line.startswith('CREATE TABLE'):
        table = line.split(' ')[2]
        print("transform table: {}".format(table))

        comments = []
        indexs = []

        output += '--\n-- Table structure for table {} \n--\n'.format(table)

    line = line.replace('`', '')
    line = line.replace(' int ', ' integer ')
    line = line.replace(' tinyint ', ' smallint ')
    line = line.replace(' double ', ' double precision ')
    line = line.replace('(json_object())', "'{}'::json")
    line = line.replace('(json_array())', "'[]'::json")
    line = line.replace('CREATE TABLE', 'CREATE TABLE IF NOT EXISTS')

    line = re.sub(r'tinyint\([0-9]+\)', 'smallint', line)
    line = re.sub(r'int\([0-9]+\)', 'integer', line)
    line = re.sub(r'bigint\([0-9]+\)', 'bigint', line)
    line = re.sub(r'CHARACTER SET \w+ ', '', line)
    line = re.sub(r'COLLATE \w+ ', '', line)

    search_auth_increment = re.search('AUTO_INCREMENT', line, re.M | re.I)
    if search_auth_increment:
        line = re.sub(' AUTO_INCREMENT ', ' ', line)
        line = line.replace('integer', 'serial')
        line = line.replace('bigint', 'serial')

    if line.strip().startswith('KEY'):
        nl = line.strip()
        field = re.search(r'\(.+\)', nl, re.M | re.I).group()
        field = field.strip('(')
        field = field.strip(')')
        index = 'CREATE INDEX IF NOT EXISTS {}_{}_index ON {} ({});'.format(
            table, field, table, field)
        print("INDEX: {}".format(index))
        indexs.append(index)
        continue

    if line.strip().startswith('UNIQUE KEY'):
        nl = line.strip()
        field = re.search(r'\(.+\)', nl, re.M | re.I).group()
        field = field.strip('(')
        field = field.strip(')')
        index = 'CREATE UNIQUE INDEX IF NOT EXISTS {}_{}_index ON {} ({});'.format(
            table, field, table, field)
        print("UNIQUE INDEX: {}".format(index))
        indexs.append(index)
        continue

    if not line.startswith(') ') and re.search(r'COMMENT \'.*\'', line, re.M | re.I):
        nl = line.strip()
        field = nl.split(' ')[0]
        comment = re.search(r'COMMENT \'.+\'', line, re.M | re.I).group()
        comment = comment.strip('COMMENT ').decode(
            "utf-8").replace(u'\uff0c', ', ').encode("utf-8")
        comment = "COMMENT ON COLUMN {}.{} IS {};".format(
            table, field, comment)
        print("COMMENT: {}".format(comment))
        comments.append(comment)
        line = re.sub(r' COMMENT \'.+\'', '', line)

    if line.startswith(') '):
        search = re.search(r'COMMENT=\'.*\'', line, re.M | re.I)
        if search:
            comment = re.search(r'\'.+\'', line, re.M | re.I).group()
            comment = "COMMENT ON TABLE {} IS {};".format(table, comment)
            print("COMMENT: {}".format(comment))
            comments.append(comment)

        line = ");\n"
        output += line

        if len(indexs) > 0:
            output += '--\n-- Table {} indexs \n--\n'.format(table)

            for idx in indexs:
                output += idx + "\n"

        if len(comments) > 0:
            output += '--\n-- Table {} comments \n--\n'.format(table)

            for comment in comments:
                output += comment + "\n"

        continue

    output += line

fi.close()

path = "../sql/{}_init_tables.up.sql".format(str(int(time.time())))
print("output file: {}".format(path))

fo = open(path, 'w')
output = output.replace(',\n)', '\n)')
fo.write(output.strip())
fo.close()
