#!/usr/bin/env python
# -*- coding: utf-8 -*-
import gen_code.proto.person_pb2 as test_pb2


def serialize():
    person = test_pb2.Person()
    person.name = "123"
    person.email = 123
    phone = person.phones.add()
    phone.number = "2345"
    phone.type = person.PhoneType.HOME
    with open("file.txt", "wb") as f:
        f.write(person.SerializeToString())
    return

def unserialize():
    person = test_pb2.Person()
    with open("file.txt", "rb") as f:
        person.ParseFromString(f.read())
    print('*' * 80)
    print (person)
    data = person.phones
    print (data[0])
    print('*' * 80)


if __name__ == "__main__":
    serialize()
    unserialize()
    pass