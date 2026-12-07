__int64 *__fastcall sub_46EF35C43380(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)())
{
  __int64 *result; // rax
  __int64 v28; // rdx
  __int64 v29; // rsi
  void *v30; // [rsp+108h] [rbp+20h] BYREF

  result = a2;
  v28 = *a3;
  if ( *a3 != 0 )
  {
    v29 = *result;
    if ( *result != 0 )
    {
      v30 = &unk_46EF43E2F3A1;
      a5 = &unk_46EF43E3BA2C;
      a6 = sub_46EF37197C10;
      a7 = &unk_46EF43E2E64C;
      a8 = &unk_46EF43E3BA40;
      a9 = sub_46EF37197CE0;
      a10 = &unk_46EF43E2E8F7;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF37197DC0;
      a13 = &unk_46EF43E2EF48;
      a14 = &unk_46EF43E2EF60;
      a15 = sub_46EF37197F70;
      a16 = &unk_46EF43E2EF75;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF37198940;
      a19 = &unk_46EF43E2EF7E;
      a20 = &unk_46EF43E2EF90;
      a21 = sub_46EF371993B0;
      a22 = &unk_46EF43E3BA58;
      a23 = &unk_46EF43E3BA5B;
      a24 = sub_46EF37199E50;
      a25 = &unk_46EF43E3BA65;
      a26 = &unk_46EF43E3BA5B;
      a27 = sub_46EF37199F50;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v29 + 1720LL))(
                            v29,
                            v28,
                            &v30,
                            8);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 1824LL))(v29);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 128LL))(v29);
      }
    }
  }
  return result;
}
