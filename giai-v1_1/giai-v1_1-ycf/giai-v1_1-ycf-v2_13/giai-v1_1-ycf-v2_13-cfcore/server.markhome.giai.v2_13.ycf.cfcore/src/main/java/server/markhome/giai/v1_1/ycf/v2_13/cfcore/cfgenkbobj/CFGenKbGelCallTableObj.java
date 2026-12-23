/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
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

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public class CFGenKbGelCallTableObj
	implements ICFGenKbGelCallTableObj
{
	protected ICFGenKbSchemaObj schema;
	private Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> members;
	private Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> allGelCall;
	private Map< CFGenKbGelInstructionByTenantIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByTenantIdx;
	private Map< CFGenKbGelInstructionByGelCacheIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByGelCacheIdx;
	private Map< CFGenKbGelInstructionByChainIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByChainIdx;
	private Map< CFGenKbGelCallByCacheIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByCacheIdx;
	private Map< CFGenKbGelCallBySeqIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexBySeqIdx;
	private Map< CFGenKbGelCallByCallInstIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByCallInstIdx;
	private Map< CFGenKbGelCallByPrevInstIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByPrevInstIdx;
	private Map< CFGenKbGelCallByNextInstIdxKey,
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > > indexByNextInstIdx;
	public static String TABLE_NAME = "GelCall";
	public static String TABLE_DBNAME = "gelcall";

	public CFGenKbGelCallTableObj() {
		schema = null;
		members = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
	}

	public CFGenKbGelCallTableObj( ICFGenKbSchemaObj argSchema ) {
		schema = (ICFGenKbSchemaObj)argSchema;
		members = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
	}

	public ICFGenKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFGenKbSchemaObj value ) {
		schema = (ICFGenKbSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( null );
	}


	public void minimizeMemory() {
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
		List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
		ICFGenKbGelCallObj cur = null;
		Iterator<ICFGenKbGelCallObj> iter = members.values().iterator();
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
	 *	CFGenKbGelCallObj.
	 */
	public ICFGenKbGelCallObj newInstance() {
		ICFGenKbGelCallObj inst = new CFGenKbGelCallObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbGelCallObj.
	 */
	public ICFGenKbGelCallEditObj newEditInstance( ICFGenKbGelCallObj orig ) {
		ICFGenKbGelCallEditObj edit = new CFGenKbGelCallEditObj( orig );
		return( edit );
	}

	public ICFGenKbGelCallObj realiseGelCall( ICFGenKbGelCallObj Obj ) {
		ICFGenKbGelCallObj obj = Obj;
		CFGenKbGelInstructionPKey pkey = obj.getPKey();
		ICFGenKbGelCallObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFGenKbGelCallObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				CFGenKbGelInstructionByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				CFGenKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					indexByGelCacheIdx.remove( keyGelCacheIdx );
				}
			}

			if( indexByChainIdx != null ) {
				CFGenKbGelInstructionByChainIdxKey keyChainIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}

			if( indexByCacheIdx != null ) {
				CFGenKbGelCallByCacheIdxKey keyCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.remove( keepObj.getPKey() );
					if( mapCacheIdx.size() <= 0 ) {
						indexByCacheIdx.remove( keyCacheIdx );
					}
				}
			}

			if( indexBySeqIdx != null ) {
				CFGenKbGelCallBySeqIdxKey keySeqIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.remove( keepObj.getPKey() );
					if( mapSeqIdx.size() <= 0 ) {
						indexBySeqIdx.remove( keySeqIdx );
					}
				}
			}

			if( indexByCallInstIdx != null ) {
				CFGenKbGelCallByCallInstIdxKey keyCallInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.remove( keepObj.getPKey() );
					if( mapCallInstIdx.size() <= 0 ) {
						indexByCallInstIdx.remove( keyCallInstIdx );
					}
				}
			}

			if( indexByPrevInstIdx != null ) {
				CFGenKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.remove( keepObj.getPKey() );
					if( mapPrevInstIdx.size() <= 0 ) {
						indexByPrevInstIdx.remove( keyPrevInstIdx );
					}
				}
			}

			if( indexByNextInstIdx != null ) {
				CFGenKbGelCallByNextInstIdxKey keyNextInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.remove( keepObj.getPKey() );
					if( mapNextInstIdx.size() <= 0 ) {
						indexByNextInstIdx.remove( keyNextInstIdx );
					}
				}
			}
			// Keep passing the new object because it's the one with the buffer
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				CFGenKbGelInstructionByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				CFGenKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				CFGenKbGelInstructionByChainIdxKey keyChainIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCacheIdx != null ) {
				CFGenKbGelCallByCacheIdxKey keyCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySeqIdx != null ) {
				CFGenKbGelCallBySeqIdxKey keySeqIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCallInstIdx != null ) {
				CFGenKbGelCallByCallInstIdxKey keyCallInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByPrevInstIdx != null ) {
				CFGenKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextInstIdx != null ) {
				CFGenKbGelCallByNextInstIdxKey keyNextInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelCall != null ) {
				allGelCall.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelCall != null ) {
				allGelCall.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				CFGenKbGelInstructionByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				CFGenKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				CFGenKbGelInstructionByChainIdxKey keyChainIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCacheIdx != null ) {
				CFGenKbGelCallByCacheIdxKey keyCacheIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySeqIdx != null ) {
				CFGenKbGelCallBySeqIdxKey keySeqIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCallInstIdx != null ) {
				CFGenKbGelCallByCallInstIdxKey keyCallInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByPrevInstIdx != null ) {
				CFGenKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextInstIdx != null ) {
				CFGenKbGelCallByNextInstIdxKey keyNextInstIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFGenKbGelCallObj createGelCall( ICFGenKbGelCallObj Obj ) {
		ICFGenKbGelCallObj obj = Obj;
		CFGenKbGelCallBuff buff = obj.getGelCallBuff();
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().createGelCall(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		if( obj.getPKey().getClassCode().equals( "a91c" ) ) {
			obj = (ICFGenKbGelCallObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	public ICFGenKbGelCallObj readGelCall( CFGenKbGelInstructionPKey pkey ) {
		return( readGelCall( pkey, false ) );
	}

	public ICFGenKbGelCallObj readGelCall( CFGenKbGelInstructionPKey pkey, boolean forceRead ) {
		ICFGenKbGelCallObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFGenKbGelCallBuff readBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedByPIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredGelCacheId(),
				pkey.getRequiredGelInstId() );
			if( readBuff != null ) {
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( readBuff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFGenKbGelCallObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbGelCallObj readCachedGelCall( CFGenKbGelInstructionPKey pkey ) {
		ICFGenKbGelCallObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeGelCall( ICFGenKbGelCallObj obj )
	{
		final String S_ProcName = "CFGenKbGelCallTableObj.reallyDeepDisposeGelCall() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFGenKbGelInstructionPKey pkey = obj.getPKey();
		ICFGenKbGelCallObj existing = readCachedGelCall( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFGenKbGelCallByCacheIdxKey keyCacheIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
		keyCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		CFGenKbGelCallBySeqIdxKey keySeqIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
		keySeqIdx.setOptionalSeqInstTenantId( existing.getOptionalSeqInstTenantId() );
		keySeqIdx.setOptionalSeqInstGelCacheId( existing.getOptionalSeqInstGelCacheId() );
		keySeqIdx.setOptionalSeqInstId( existing.getOptionalSeqInstId() );

		CFGenKbGelCallByCallInstIdxKey keyCallInstIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
		keyCallInstIdx.setOptionalCallInstTenantId( existing.getOptionalCallInstTenantId() );
		keyCallInstIdx.setOptionalCallInstGelCacheId( existing.getOptionalCallInstGelCacheId() );
		keyCallInstIdx.setOptionalCallInstId( existing.getOptionalCallInstId() );

		CFGenKbGelCallByPrevInstIdxKey keyPrevInstIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
		keyPrevInstIdx.setOptionalPrevInstTenantId( existing.getOptionalPrevInstTenantId() );
		keyPrevInstIdx.setOptionalPrevInstGelCacheId( existing.getOptionalPrevInstGelCacheId() );
		keyPrevInstIdx.setOptionalPrevInstGelInstId( existing.getOptionalPrevInstGelInstId() );

		CFGenKbGelCallByNextInstIdxKey keyNextInstIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
		keyNextInstIdx.setOptionalNextInstTenantId( existing.getOptionalNextInstTenantId() );
		keyNextInstIdx.setOptionalNextInstGelCacheId( existing.getOptionalNextInstGelCacheId() );
		keyNextInstIdx.setOptionalNextInstGelInstId( existing.getOptionalNextInstGelInstId() );



		if( indexByCacheIdx != null ) {
			if( indexByCacheIdx.containsKey( keyCacheIdx ) ) {
				indexByCacheIdx.get( keyCacheIdx ).remove( pkey );
				if( indexByCacheIdx.get( keyCacheIdx ).size() <= 0 ) {
					indexByCacheIdx.remove( keyCacheIdx );
				}
			}
		}

		if( indexBySeqIdx != null ) {
			if( indexBySeqIdx.containsKey( keySeqIdx ) ) {
				indexBySeqIdx.get( keySeqIdx ).remove( pkey );
				if( indexBySeqIdx.get( keySeqIdx ).size() <= 0 ) {
					indexBySeqIdx.remove( keySeqIdx );
				}
			}
		}

		if( indexByCallInstIdx != null ) {
			if( indexByCallInstIdx.containsKey( keyCallInstIdx ) ) {
				indexByCallInstIdx.get( keyCallInstIdx ).remove( pkey );
				if( indexByCallInstIdx.get( keyCallInstIdx ).size() <= 0 ) {
					indexByCallInstIdx.remove( keyCallInstIdx );
				}
			}
		}

		if( indexByPrevInstIdx != null ) {
			if( indexByPrevInstIdx.containsKey( keyPrevInstIdx ) ) {
				indexByPrevInstIdx.get( keyPrevInstIdx ).remove( pkey );
				if( indexByPrevInstIdx.get( keyPrevInstIdx ).size() <= 0 ) {
					indexByPrevInstIdx.remove( keyPrevInstIdx );
				}
			}
		}

		if( indexByNextInstIdx != null ) {
			if( indexByNextInstIdx.containsKey( keyNextInstIdx ) ) {
				indexByNextInstIdx.get( keyNextInstIdx ).remove( pkey );
				if( indexByNextInstIdx.get( keyNextInstIdx ).size() <= 0 ) {
					indexByNextInstIdx.remove( keyNextInstIdx );
				}
			}
		}


		schema.getGelInstructionTableObj().reallyDeepDisposeGelInstruction( obj );
	}
	public void deepDisposeGelCall( CFGenKbGelInstructionPKey pkey ) {
		ICFGenKbGelCallObj obj = readCachedGelCall( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbGelCallObj lockGelCall( CFGenKbGelInstructionPKey pkey ) {
		ICFGenKbGelCallObj locked = null;
		CFGenKbGelCallBuff lockBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( lockBuff.getClassCode() );
			locked.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFGenKbGelCallObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockGelCall", pkey );
		}
		return( locked );
	}

	public List<ICFGenKbGelCallObj> readAllGelCall() {
		return( readAllGelCall( false ) );
	}

	public List<ICFGenKbGelCallObj> readAllGelCall( boolean forceRead ) {
		final String S_ProcName = "readAllGelCall";
		if( ( allGelCall == null ) || forceRead ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> map = new HashMap<CFGenKbGelInstructionPKey,ICFGenKbGelCallObj>();
			allGelCall = map;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readAllDerived( schema.getAuthorization() );
			CFGenKbGelCallBuff buff;
			ICFGenKbGelCallObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
			}
		}
		int len = allGelCall.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = allGelCall.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readCachedAllGelCall() {
		final String S_ProcName = "readCachedAllGelCall";
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( allGelCall != null ) {
			int len = allGelCall.size();
			ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
			Iterator<ICFGenKbGelCallObj> valIter = allGelCall.values().iterator();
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
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelCallByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	public ICFGenKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		CFGenKbGelInstructionPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		ICFGenKbGelCallObj obj = readGelCall( pkey, forceRead );
		return( obj );
	}

	public List<ICFGenKbGelCallObj> readGelCallByTenantIdx( long TenantId )
	{
		return( readGelCallByTenantIdx( TenantId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByTenantIdx";
		CFGenKbGelInstructionByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelInstructionByTenantIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelInstructionObj obj;
			CFGenKbGelInstructionBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelInstruction().readDerivedByTenantIdx( schema.getAuthorization(),
				TenantId );
			CFGenKbGelInstructionBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCallByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByGelCacheIdx";
		CFGenKbGelInstructionByGelCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< CFGenKbGelInstructionByGelCacheIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelInstructionObj obj;
			CFGenKbGelInstructionBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelInstruction().readDerivedByGelCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
			CFGenKbGelInstructionBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelCallByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByChainIdx";
		CFGenKbGelInstructionByChainIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< CFGenKbGelInstructionByChainIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelInstructionObj obj;
			CFGenKbGelInstructionBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelInstruction().readDerivedByChainIdx( schema.getAuthorization(),
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			CFGenKbGelInstructionBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCallByCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByCacheIdx";
		CFGenKbGelCallByCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByCacheIdx == null ) {
			indexByCacheIdx = new HashMap< CFGenKbGelCallByCacheIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByCacheIdx.containsKey( key ) ) {
			dict = indexByCacheIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelCallObj obj;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedByCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
			CFGenKbGelCallBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCacheIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		return( readGelCallBySeqIdx( SeqInstTenantId,
			SeqInstGelCacheId,
			SeqInstId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallBySeqIdx";
		CFGenKbGelCallBySeqIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexBySeqIdx == null ) {
			indexBySeqIdx = new HashMap< CFGenKbGelCallBySeqIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexBySeqIdx.containsKey( key ) ) {
			dict = indexBySeqIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelCallObj obj;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedBySeqIdx( schema.getAuthorization(),
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
			CFGenKbGelCallBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySeqIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		return( readGelCallByCallInstIdx( CallInstTenantId,
			CallInstGelCacheId,
			CallInstId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByCallInstIdx";
		CFGenKbGelCallByCallInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByCallInstIdx == null ) {
			indexByCallInstIdx = new HashMap< CFGenKbGelCallByCallInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByCallInstIdx.containsKey( key ) ) {
			dict = indexByCallInstIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelCallObj obj;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedByCallInstIdx( schema.getAuthorization(),
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
			CFGenKbGelCallBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCallInstIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		return( readGelCallByPrevInstIdx( PrevInstTenantId,
			PrevInstGelCacheId,
			PrevInstGelInstId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByPrevInstIdx";
		CFGenKbGelCallByPrevInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByPrevInstIdx == null ) {
			indexByPrevInstIdx = new HashMap< CFGenKbGelCallByPrevInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByPrevInstIdx.containsKey( key ) ) {
			dict = indexByPrevInstIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelCallObj obj;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedByPrevInstIdx( schema.getAuthorization(),
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
			CFGenKbGelCallBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByPrevInstIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		return( readGelCallByNextInstIdx( NextInstTenantId,
			NextInstGelCacheId,
			NextInstGelInstId,
			false ) );
	}

	public List<ICFGenKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByNextInstIdx";
		CFGenKbGelCallByNextInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
		if( indexByNextInstIdx == null ) {
			indexByNextInstIdx = new HashMap< CFGenKbGelCallByNextInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByNextInstIdx.containsKey( key ) ) {
			dict = indexByNextInstIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj>();
			ICFGenKbGelCallObj obj;
			CFGenKbGelCallBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().readDerivedByNextInstIdx( schema.getAuthorization(),
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
			CFGenKbGelCallBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFGenKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCallObj realised = (ICFGenKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNextInstIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
		Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFGenKbGelCallObj readCachedGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		ICFGenKbGelCallObj obj = null;
		CFGenKbGelInstructionPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelCall( pkey );
		return( obj );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelCallByTenantIdx";
		CFGenKbGelInstructionByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByTenantIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelCallByGelCacheIdx";
		CFGenKbGelInstructionByGelCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByGelCacheIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByChainIdx";
		CFGenKbGelInstructionByChainIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByChainIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelCallByCacheIdx";
		CFGenKbGelCallByCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByCacheIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByCacheIdx.containsKey( key ) ) {
				dict = indexByCacheIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "readCachedGelCallBySeqIdx";
		CFGenKbGelCallBySeqIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexBySeqIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexBySeqIdx.containsKey( key ) ) {
				dict = indexBySeqIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "readCachedGelCallByCallInstIdx";
		CFGenKbGelCallByCallInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByCallInstIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByCallInstIdx.containsKey( key ) ) {
				dict = indexByCallInstIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByPrevInstIdx";
		CFGenKbGelCallByPrevInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByPrevInstIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByPrevInstIdx.containsKey( key ) ) {
				dict = indexByPrevInstIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelCallObj> readCachedGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByNextInstIdx";
		CFGenKbGelCallByNextInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		ArrayList<ICFGenKbGelCallObj> arrayList = new ArrayList<ICFGenKbGelCallObj>();
		if( indexByNextInstIdx != null ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict;
			if( indexByNextInstIdx.containsKey( key ) ) {
				dict = indexByNextInstIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCallObj arr[] = new ICFGenKbGelCallObj[len];
				Iterator<ICFGenKbGelCallObj> valIter = dict.values().iterator();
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
			ICFGenKbGelCallObj obj;
			Iterator<ICFGenKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCallObj> cmp = new Comparator<ICFGenKbGelCallObj>() {
			public int compare( ICFGenKbGelCallObj lhs, ICFGenKbGelCallObj rhs ) {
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
					CFGenKbGelInstructionPKey lhsPKey = lhs.getPKey();
					CFGenKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		ICFGenKbGelCallObj obj = readCachedGelCallByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeGelCallByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelCallByTenantIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelCallByGelCacheIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByChainIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelCallByCacheIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "deepDisposeGelCallBySeqIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallBySeqIdx( SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByCallInstIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByCallInstIdx( CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByPrevInstIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByPrevInstIdx( PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByNextInstIdx";
		ICFGenKbGelCallObj obj;
		List<ICFGenKbGelCallObj> arrayList = readCachedGelCallByNextInstIdx( NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFGenKbGelCallObj updateGelCall( ICFGenKbGelCallObj Obj ) {
		ICFGenKbGelCallObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().updateGelCall( schema.getAuthorization(),
			Obj.getGelCallBuff() );
		if( Obj.getClassCode().equals( "a91c" ) ) {
			obj = (ICFGenKbGelCallObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	public void deleteGelCall( ICFGenKbGelCallObj Obj ) {
		ICFGenKbGelCallObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCall( schema.getAuthorization(),
			obj.getGelCallBuff() );
		Obj.forget();
	}

	public void deleteGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		CFGenKbGelInstructionPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		ICFGenKbGelCallObj obj = readGelCall( pkey );
		if( obj != null ) {
			ICFGenKbGelCallEditObj editObj = (ICFGenKbGelCallEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFGenKbGelCallEditObj)obj.beginEdit();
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
		deepDisposeGelCallByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	public void deleteGelCallByTenantIdx( long TenantId )
	{
		CFGenKbGelInstructionByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelInstructionByTenantIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByTenantIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeGelCallByTenantIdx( TenantId );
	}

	public void deleteGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		CFGenKbGelInstructionByGelCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< CFGenKbGelInstructionByGelCacheIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByGelCacheIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByGelCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelCacheIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByGelCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
		}
		deepDisposeGelCallByGelCacheIdx( TenantId,
				GelCacheId );
	}

	public void deleteGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		CFGenKbGelInstructionByChainIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelInstruction().newChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< CFGenKbGelInstructionByChainIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByChainIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByChainIdx( schema.getAuthorization(),
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByChainIdx( schema.getAuthorization(),
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelCallByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}

	public void deleteGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		CFGenKbGelCallByCacheIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByCacheIdx == null ) {
			indexByCacheIdx = new HashMap< CFGenKbGelCallByCacheIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByCacheIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByCacheIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCacheIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByCacheIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId );
		}
		deepDisposeGelCallByCacheIdx( TenantId,
				GelCacheId );
	}

	public void deleteGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		CFGenKbGelCallBySeqIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newSeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		if( indexBySeqIdx == null ) {
			indexBySeqIdx = new HashMap< CFGenKbGelCallBySeqIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexBySeqIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexBySeqIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallBySeqIdx( schema.getAuthorization(),
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySeqIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallBySeqIdx( schema.getAuthorization(),
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
		}
		deepDisposeGelCallBySeqIdx( SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
	}

	public void deleteGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		CFGenKbGelCallByCallInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		if( indexByCallInstIdx == null ) {
			indexByCallInstIdx = new HashMap< CFGenKbGelCallByCallInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByCallInstIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByCallInstIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByCallInstIdx( schema.getAuthorization(),
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCallInstIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByCallInstIdx( schema.getAuthorization(),
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
		}
		deepDisposeGelCallByCallInstIdx( CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
	}

	public void deleteGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		CFGenKbGelCallByPrevInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		if( indexByPrevInstIdx == null ) {
			indexByPrevInstIdx = new HashMap< CFGenKbGelCallByPrevInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByPrevInstIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByPrevInstIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByPrevInstIdx( schema.getAuthorization(),
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByPrevInstIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByPrevInstIdx( schema.getAuthorization(),
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
		}
		deepDisposeGelCallByPrevInstIdx( PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
	}

	public void deleteGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		CFGenKbGelCallByNextInstIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCall().newNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		if( indexByNextInstIdx == null ) {
			indexByNextInstIdx = new HashMap< CFGenKbGelCallByNextInstIdxKey,
				Map< CFGenKbGelInstructionPKey, ICFGenKbGelCallObj > >();
		}
		if( indexByNextInstIdx.containsKey( key ) ) {
			Map<CFGenKbGelInstructionPKey, ICFGenKbGelCallObj> dict = indexByNextInstIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByNextInstIdx( schema.getAuthorization(),
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
			Iterator<ICFGenKbGelCallObj> iter = dict.values().iterator();
			ICFGenKbGelCallObj obj;
			List<ICFGenKbGelCallObj> toForget = new LinkedList<ICFGenKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNextInstIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCall().deleteGelCallByNextInstIdx( schema.getAuthorization(),
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
		}
		deepDisposeGelCallByNextInstIdx( NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
	}
}
