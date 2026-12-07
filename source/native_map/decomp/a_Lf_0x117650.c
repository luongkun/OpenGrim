__int64 *__fastcall sub_46EF35C07650(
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
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+2E8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2EFFB;
      a5 = &unk_46EF43E34112;
      a6 = sub_46EF3BD95FC0;
      a7 = &unk_46EF43E2E1FF;
      a8 = &unk_46EF43E34121;
      a9 = sub_46EF3BD954B0;
      a10 = &unk_46EF43E3412A;
      a11 = &unk_46EF43E3412D;
      a12 = sub_46EF3BD961E0;
      a13 = &unk_46EF43E2F09F;
      a14 = &unk_46EF43E33D42;
      a15 = sub_46EF3BD96D60;
      a16 = &unk_46EF43E2EDEC;
      a17 = &unk_46EF43E34136;
      a18 = sub_46EF3BD97840;
      a19 = &unk_46EF43E2E64C;
      a20 = &unk_46EF43E34145;
      a21 = sub_46EF3BD97CF0;
      a22 = &unk_46EF43E2E354;
      a23 = &unk_46EF43E34154;
      a24 = sub_46EF3BD98D80;
      a25 = &unk_46EF43E2EF48;
      a26 = &unk_46EF43E2EF60;
      a27 = sub_46EF3BD980F0;
      a28 = &unk_46EF43E2EF75;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF3BD99B00;
      a31 = &unk_46EF43E2EF7E;
      a32 = &unk_46EF43E2EF90;
      a33 = sub_46EF3BD9A8B0;
      a34 = &unk_46EF43E34163;
      a35 = &unk_46EF43E34166;
      a36 = sub_46EF3BD9B650;
      a37 = &unk_46EF43E3416F;
      a38 = &unk_46EF43E34172;
      a39 = sub_46EF3BD9B750;
      a40 = &unk_46EF43E3417C;
      a41 = &unk_46EF43E3417F;
      a42 = sub_46EF3BD9B850;
      a43 = &unk_46EF43E34188;
      a44 = &unk_46EF43E2E564;
      a45 = sub_46EF3BD9B950;
      a46 = &unk_46EF43E3418B;
      a47 = &unk_46EF43E2E564;
      a48 = sub_46EF3BD9BA50;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E238;
      a51 = sub_46EF3BD9BB50;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E23E;
      a54 = sub_46EF3BD9CB70;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E250;
      a57 = sub_46EF3BD9D8E0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E270;
      a60 = sub_46EF3BD9E0C0;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E270;
      a63 = sub_46EF3BD9E540;
      a64 = &unk_46EF43E2E2C0;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x4D8] = (unsigned __int64)sub_46EF3BD9E920;
      STACK[0x4E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4F0] = (unsigned __int64)sub_46EF3BDA0930;
      STACK[0x4F8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x508] = (unsigned __int64)sub_46EF3BDA10B0;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x520] = (unsigned __int64)sub_46EF3BDA1510;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x538] = (unsigned __int64)sub_46EF3BDA4A30;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x550] = (unsigned __int64)sub_46EF3BDA6850;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x568] = (unsigned __int64)sub_46EF3BDA6F00;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E34190;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x580] = (unsigned __int64)sub_46EF3BDA80B0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            28);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
