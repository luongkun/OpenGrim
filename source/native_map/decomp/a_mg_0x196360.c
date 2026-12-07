__int64 *__fastcall sub_46EF35C86360(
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
        __int64 (__fastcall *a21)())
{
  __int64 *result; // rax
  __int64 v22; // rdx
  __int64 v23; // rsi
  void *v24; // [rsp+D8h] [rbp+20h] BYREF

  result = a2;
  v22 = *a3;
  if ( *a3 != 0 )
  {
    v23 = *result;
    if ( *result != 0 )
    {
      v24 = &unk_46EF43E2EDF0;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF3BFD5CC0;
      a7 = &unk_46EF43E2EF48;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF3BFD6120;
      a10 = &unk_46EF43E2EF75;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF3BFD6AF0;
      a13 = &unk_46EF43E2EF7E;
      a14 = &unk_46EF43E2EF90;
      a15 = sub_46EF3BFD7560;
      a16 = &unk_46EF43E440E2;
      a17 = &unk_46EF43E440F0;
      a18 = sub_46EF3BFD8000;
      a19 = &unk_46EF43E4411D;
      a20 = &unk_46EF43E440F0;
      a21 = sub_46EF3BFD8100;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v23 + 1720LL))(
                            v23,
                            v22,
                            &v24,
                            6);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 1824LL))(v23);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 128LL))(v23);
      }
    }
  }
  return result;
}
