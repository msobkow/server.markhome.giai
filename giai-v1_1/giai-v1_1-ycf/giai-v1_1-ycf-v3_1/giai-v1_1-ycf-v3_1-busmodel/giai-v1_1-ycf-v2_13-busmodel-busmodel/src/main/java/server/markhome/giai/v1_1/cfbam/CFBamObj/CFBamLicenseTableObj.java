/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Generated Business Application Model
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These driver data files are part of MSS Code Factory 3.1, intended to be used with the Yorkton Code Fractal 3.1 Knowledge Base and executables.
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements
 *	for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model is an "ethical" project because all of the source code requires that users, developers, integrators, or
 *	distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court
 *	of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;

public class CFBamLicenseTableObj
	implements ICFBamLicenseTableObj
{
	protected ICFBamSchemaObj schema;
	private Map<CFIntLicensePKey, ICFIntLicenseObj> members;
	private Map<CFIntLicensePKey, ICFIntLicenseObj> allLicense;
	private Map< CFIntLicenseByLicnTenantIdxKey,
		Map<CFIntLicensePKey, ICFIntLicenseObj > > indexByLicnTenantIdx;
	private Map< CFIntLicenseByDomainIdxKey,
		Map<CFIntLicensePKey, ICFIntLicenseObj > > indexByDomainIdx;
	private Map< CFIntLicenseByUNameIdxKey,
		ICFIntLicenseObj > indexByUNameIdx;
	public static String TABLE_NAME = "License";
	public static String TABLE_DBNAME = "licn";

	public CFBamLicenseTableObj() {
		schema = null;
		members = new HashMap<CFIntLicensePKey, ICFIntLicenseObj>();
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
	}

	public CFBamLicenseTableObj( ICFIntSchemaObj argSchema ) {
		schema = (ICFBamSchemaObj)argSchema;
		members = new HashMap<CFIntLicensePKey, ICFIntLicenseObj>();
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
	}

	public ICFIntSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFIntSchemaObj value ) {
		schema = (ICFBamSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( ICFBamTenantObj.class );
	}


	public void minimizeMemory() {
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
		List<ICFIntLicenseObj> toForget = new LinkedList<ICFIntLicenseObj>();
		ICFIntLicenseObj cur = null;
		Iterator<ICFIntLicenseObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamLicenseObj.
	 */
	public ICFIntLicenseObj newInstance() {
		ICFIntLicenseObj inst = new CFBamLicenseObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamLicenseObj.
	 */
	public ICFIntLicenseEditObj newEditInstance( ICFIntLicenseObj orig ) {
		ICFIntLicenseEditObj edit = new CFBamLicenseEditObj( orig );
		return( edit );
	}

	public ICFIntLicenseObj realiseLicense( ICFIntLicenseObj Obj ) {
		ICFIntLicenseObj obj = Obj;
		CFIntLicensePKey pkey = obj.getPKey();
		ICFIntLicenseObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFIntLicenseObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByLicnTenantIdx != null ) {
				CFIntLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.remove( keepObj.getPKey() );
					if( mapLicnTenantIdx.size() <= 0 ) {
						indexByLicnTenantIdx.remove( keyLicnTenantIdx );
					}
				}
			}

			if( indexByDomainIdx != null ) {
				CFIntLicenseByDomainIdxKey keyDomainIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
				keyDomainIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.remove( keepObj.getPKey() );
					if( mapDomainIdx.size() <= 0 ) {
						indexByDomainIdx.remove( keyDomainIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				CFIntLicenseByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByLicnTenantIdx != null ) {
				CFIntLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDomainIdx != null ) {
				CFIntLicenseByDomainIdxKey keyDomainIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
				keyDomainIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				CFIntLicenseByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allLicense != null ) {
				allLicense.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allLicense != null ) {
				allLicense.put( keepObj.getPKey(), keepObj );
			}

			if( indexByLicnTenantIdx != null ) {
				CFIntLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDomainIdx != null ) {
				CFIntLicenseByDomainIdxKey keyDomainIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
				keyDomainIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<CFIntLicensePKey, ICFIntLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				CFIntLicenseByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	public ICFIntLicenseObj createLicense( ICFIntLicenseObj Obj ) {
		ICFIntLicenseObj obj = Obj;
		CFIntLicenseBuff buff = obj.getLicenseBuff();
		((ICFBamSchema)schema.getBackingStore()).getTableLicense().createLicense(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFIntLicenseObj readLicense( CFIntLicensePKey pkey ) {
		return( readLicense( pkey, false ) );
	}

	public ICFIntLicenseObj readLicense( CFIntLicensePKey pkey, boolean forceRead ) {
		ICFIntLicenseObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFIntLicenseBuff readBuff = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFIntLicenseObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFIntLicenseObj readCachedLicense( CFIntLicensePKey pkey ) {
		ICFIntLicenseObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeLicense( ICFIntLicenseObj obj )
	{
		final String S_ProcName = "CFBamLicenseTableObj.reallyDeepDisposeLicense() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFIntLicensePKey pkey = obj.getPKey();
		ICFIntLicenseObj existing = readCachedLicense( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFIntLicenseByLicnTenantIdxKey keyLicnTenantIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
		keyLicnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFIntLicenseByDomainIdxKey keyDomainIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
		keyDomainIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		CFIntLicenseByUNameIdxKey keyUNameIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByLicnTenantIdx != null ) {
			if( indexByLicnTenantIdx.containsKey( keyLicnTenantIdx ) ) {
				indexByLicnTenantIdx.get( keyLicnTenantIdx ).remove( pkey );
				if( indexByLicnTenantIdx.get( keyLicnTenantIdx ).size() <= 0 ) {
					indexByLicnTenantIdx.remove( keyLicnTenantIdx );
				}
			}
		}

		if( indexByDomainIdx != null ) {
			if( indexByDomainIdx.containsKey( keyDomainIdx ) ) {
				indexByDomainIdx.get( keyDomainIdx ).remove( pkey );
				if( indexByDomainIdx.get( keyDomainIdx ).size() <= 0 ) {
					indexByDomainIdx.remove( keyDomainIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	public void deepDisposeLicense( CFIntLicensePKey pkey ) {
		ICFIntLicenseObj obj = readCachedLicense( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFIntLicenseObj lockLicense( CFIntLicensePKey pkey ) {
		ICFIntLicenseObj locked = null;
		CFIntLicenseBuff lockBuff = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getLicenseTableObj().newInstance();
			locked.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFIntLicenseObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockLicense", pkey );
		}
		return( locked );
	}

	public List<ICFIntLicenseObj> readAllLicense() {
		return( readAllLicense( false ) );
	}

	public List<ICFIntLicenseObj> readAllLicense( boolean forceRead ) {
		final String S_ProcName = "readAllLicense";
		if( ( allLicense == null ) || forceRead ) {
			Map<CFIntLicensePKey, ICFIntLicenseObj> map = new HashMap<CFIntLicensePKey,ICFIntLicenseObj>();
			allLicense = map;
			CFIntLicenseBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().readAllDerived( schema.getAuthorization() );
			CFIntLicenseBuff buff;
			ICFIntLicenseObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
				obj.setBuff( buff );
				ICFIntLicenseObj realised = (ICFIntLicenseObj)obj.realise();
			}
		}
		int len = allLicense.size();
		ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
		Iterator<ICFIntLicenseObj> valIter = allLicense.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFIntLicenseObj> readCachedAllLicense() {
		final String S_ProcName = "readCachedAllLicense";
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>();
		if( allLicense != null ) {
			int len = allLicense.size();
			ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
			Iterator<ICFIntLicenseObj> valIter = allLicense.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFIntLicenseObj readLicenseByIdIdx( long TenantId,
		long Id )
	{
		return( readLicenseByIdIdx( TenantId,
			Id,
			false ) );
	}

	public ICFIntLicenseObj readLicenseByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		CFIntLicensePKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFIntLicenseObj obj = readLicense( pkey, forceRead );
		return( obj );
	}

	public List<ICFIntLicenseObj> readLicenseByLicnTenantIdx( long TenantId )
	{
		return( readLicenseByLicnTenantIdx( TenantId,
			false ) );
	}

	public List<ICFIntLicenseObj> readLicenseByLicnTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readLicenseByLicnTenantIdx";
		CFIntLicenseByLicnTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFIntLicensePKey, ICFIntLicenseObj> dict;
		if( indexByLicnTenantIdx == null ) {
			indexByLicnTenantIdx = new HashMap< CFIntLicenseByLicnTenantIdxKey,
				Map< CFIntLicensePKey, ICFIntLicenseObj > >();
		}
		if( ( ! forceRead ) && indexByLicnTenantIdx.containsKey( key ) ) {
			dict = indexByLicnTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFIntLicensePKey, ICFIntLicenseObj>();
			ICFIntLicenseObj obj;
			CFIntLicenseBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().readDerivedByLicnTenantIdx( schema.getAuthorization(),
				TenantId );
			CFIntLicenseBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
				obj.setBuff( buff );
				ICFIntLicenseObj realised = (ICFIntLicenseObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLicnTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
		Iterator<ICFIntLicenseObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFIntLicenseObj> readLicenseByDomainIdx( long TenantId,
		long TopDomainId )
	{
		return( readLicenseByDomainIdx( TenantId,
			TopDomainId,
			false ) );
	}

	public List<ICFIntLicenseObj> readLicenseByDomainIdx( long TenantId,
		long TopDomainId,
		boolean forceRead )
	{
		final String S_ProcName = "readLicenseByDomainIdx";
		CFIntLicenseByDomainIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		Map<CFIntLicensePKey, ICFIntLicenseObj> dict;
		if( indexByDomainIdx == null ) {
			indexByDomainIdx = new HashMap< CFIntLicenseByDomainIdxKey,
				Map< CFIntLicensePKey, ICFIntLicenseObj > >();
		}
		if( ( ! forceRead ) && indexByDomainIdx.containsKey( key ) ) {
			dict = indexByDomainIdx.get( key );
		}
		else {
			dict = new HashMap<CFIntLicensePKey, ICFIntLicenseObj>();
			ICFIntLicenseObj obj;
			CFIntLicenseBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().readDerivedByDomainIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId );
			CFIntLicenseBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
				obj.setBuff( buff );
				ICFIntLicenseObj realised = (ICFIntLicenseObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDomainIdx.put( key, dict );
		}
		int len = dict.size();
		ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
		Iterator<ICFIntLicenseObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFIntLicenseObj readLicenseByUNameIdx( long TenantId,
		long TopDomainId,
		String Name )
	{
		return( readLicenseByUNameIdx( TenantId,
			TopDomainId,
			Name,
			false ) );
	}

	public ICFIntLicenseObj readLicenseByUNameIdx( long TenantId,
		long TopDomainId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFIntLicenseByUNameIdxKey,
				ICFIntLicenseObj >();
		}
		CFIntLicenseByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		ICFIntLicenseObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			CFIntLicenseBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableLicense().readDerivedByUNameIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId,
				Name );
			if( buff != null ) {
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey() );
				obj.setBuff( buff );
				obj = (ICFIntLicenseObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFIntLicenseObj readCachedLicenseByIdIdx( long TenantId,
		long Id )
	{
		ICFIntLicenseObj obj = null;
		CFIntLicensePKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedLicense( pkey );
		return( obj );
	}

	public List<ICFIntLicenseObj> readCachedLicenseByLicnTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedLicenseByLicnTenantIdx";
		CFIntLicenseByLicnTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>();
		if( indexByLicnTenantIdx != null ) {
			Map<CFIntLicensePKey, ICFIntLicenseObj> dict;
			if( indexByLicnTenantIdx.containsKey( key ) ) {
				dict = indexByLicnTenantIdx.get( key );
				int len = dict.size();
				ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
				Iterator<ICFIntLicenseObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFIntLicenseObj obj;
			Iterator<ICFIntLicenseObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFIntLicenseObj> readCachedLicenseByDomainIdx( long TenantId,
		long TopDomainId )
	{
		final String S_ProcName = "readCachedLicenseByDomainIdx";
		CFIntLicenseByDomainIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		ArrayList<ICFIntLicenseObj> arrayList = new ArrayList<ICFIntLicenseObj>();
		if( indexByDomainIdx != null ) {
			Map<CFIntLicensePKey, ICFIntLicenseObj> dict;
			if( indexByDomainIdx.containsKey( key ) ) {
				dict = indexByDomainIdx.get( key );
				int len = dict.size();
				ICFIntLicenseObj arr[] = new ICFIntLicenseObj[len];
				Iterator<ICFIntLicenseObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFIntLicenseObj obj;
			Iterator<ICFIntLicenseObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFIntLicenseObj> cmp = new Comparator<ICFIntLicenseObj>() {
			public int compare( ICFIntLicenseObj lhs, ICFIntLicenseObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFIntLicensePKey lhsPKey = lhs.getPKey();
					CFIntLicensePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFIntLicenseObj readCachedLicenseByUNameIdx( long TenantId,
		long TopDomainId,
		String Name )
	{
		ICFIntLicenseObj obj = null;
		CFIntLicenseByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<ICFIntLicenseObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFIntLicenseObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public void deepDisposeLicenseByIdIdx( long TenantId,
		long Id )
	{
		ICFIntLicenseObj obj = readCachedLicenseByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeLicenseByLicnTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeLicenseByLicnTenantIdx";
		ICFIntLicenseObj obj;
		List<ICFIntLicenseObj> arrayList = readCachedLicenseByLicnTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFIntLicenseObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeLicenseByDomainIdx( long TenantId,
		long TopDomainId )
	{
		final String S_ProcName = "deepDisposeLicenseByDomainIdx";
		ICFIntLicenseObj obj;
		List<ICFIntLicenseObj> arrayList = readCachedLicenseByDomainIdx( TenantId,
				TopDomainId );
		if( arrayList != null )  {
			Iterator<ICFIntLicenseObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeLicenseByUNameIdx( long TenantId,
		long TopDomainId,
		String Name )
	{
		ICFIntLicenseObj obj = readCachedLicenseByUNameIdx( TenantId,
				TopDomainId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFIntLicenseObj updateLicense( ICFIntLicenseObj Obj ) {
		ICFIntLicenseObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableLicense().updateLicense( schema.getAuthorization(),
			Obj.getLicenseBuff() );
		obj = (ICFIntLicenseObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteLicense( ICFIntLicenseObj Obj ) {
		ICFIntLicenseObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicense( schema.getAuthorization(),
			obj.getLicenseBuff() );
		Obj.forget();
	}

	public void deleteLicenseByIdIdx( long TenantId,
		long Id )
	{
		CFIntLicensePKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFIntLicenseObj obj = readLicense( pkey );
		if( obj != null ) {
			ICFIntLicenseEditObj editObj = (ICFIntLicenseEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFIntLicenseEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeLicenseByIdIdx( TenantId,
				Id );
	}

	public void deleteLicenseByLicnTenantIdx( long TenantId )
	{
		CFIntLicenseByLicnTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByLicnTenantIdx == null ) {
			indexByLicnTenantIdx = new HashMap< CFIntLicenseByLicnTenantIdxKey,
				Map< CFIntLicensePKey, ICFIntLicenseObj > >();
		}
		if( indexByLicnTenantIdx.containsKey( key ) ) {
			Map<CFIntLicensePKey, ICFIntLicenseObj> dict = indexByLicnTenantIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByLicnTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFIntLicenseObj> iter = dict.values().iterator();
			ICFIntLicenseObj obj;
			List<ICFIntLicenseObj> toForget = new LinkedList<ICFIntLicenseObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLicnTenantIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByLicnTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeLicenseByLicnTenantIdx( TenantId );
	}

	public void deleteLicenseByDomainIdx( long TenantId,
		long TopDomainId )
	{
		CFIntLicenseByDomainIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newDomainIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		if( indexByDomainIdx == null ) {
			indexByDomainIdx = new HashMap< CFIntLicenseByDomainIdxKey,
				Map< CFIntLicensePKey, ICFIntLicenseObj > >();
		}
		if( indexByDomainIdx.containsKey( key ) ) {
			Map<CFIntLicensePKey, ICFIntLicenseObj> dict = indexByDomainIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByDomainIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId );
			Iterator<ICFIntLicenseObj> iter = dict.values().iterator();
			ICFIntLicenseObj obj;
			List<ICFIntLicenseObj> toForget = new LinkedList<ICFIntLicenseObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByDomainIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByDomainIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId );
		}
		deepDisposeLicenseByDomainIdx( TenantId,
				TopDomainId );
	}

	public void deleteLicenseByUNameIdx( long TenantId,
		long TopDomainId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFIntLicenseByUNameIdxKey,
				ICFIntLicenseObj >();
		}
		CFIntLicenseByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryLicense().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		ICFIntLicenseObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByUNameIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableLicense().deleteLicenseByUNameIdx( schema.getAuthorization(),
				TenantId,
				TopDomainId,
				Name );
		}
		deepDisposeLicenseByUNameIdx( TenantId,
				TopDomainId,
				Name );
	}
}
